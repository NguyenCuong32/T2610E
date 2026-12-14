package com.fpt.example01.repository;

import com.fpt.example01.entities.Product;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.system.ApplicationHome;
import org.springframework.stereotype.Repository;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Repository
public class JsonProductRepository implements IProductRepository {
    private final ObjectMapper mapper;
    private final Path file;

    public JsonProductRepository(ObjectMapper mapper, @Value("${app.products-file}") String path) {
        this.mapper = mapper;
        this.file = resolveFile(Path.of(path));
    }

    private static Path resolveFile(Path path) {
        if (path.isAbsolute()) {
            return path;
        }
        // Maven và VS Code biên dịch ứng dụng vào <dự án>/target/classes.
        Path home = new ApplicationHome(JsonProductRepository.class).getDir().toPath();
        if (home.endsWith("target/classes")) {
            home = home.getParent();
        }
        if (home.endsWith("target") && Files.exists(home.resolve("../pom.xml"))) {
            home = home.getParent();
        }
        return home.resolve(path).normalize();
    }

    @Override
    public synchronized List<Product> findAll() {
        if (Files.notExists(file)) {
            return new ArrayList<>();
        }
        Product[] products = mapper.readValue(file.toFile(), Product[].class);
        return new ArrayList<>(Arrays.asList(products));
    }

    @Override
    public Optional<Product> findById(long id) {
        return findAll().stream().filter(p -> p.getId() == id).findFirst();
    }

    @Override
    public synchronized Product create(String name, long price) {
        List<Product> products = findAll();
        long nextId = products.stream().mapToLong(Product::getId).max().orElse(0) + 1;
        Product product = new Product(nextId, name, price);
        products.add(product);
        saveAll(products);
        return product;
    }

    @Override
    public synchronized Optional<Product> update(Product product) {
        List<Product> products = findAll();
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == product.getId()) {
                products.set(i, product);
                saveAll(products);
                return Optional.of(product);
            }
        }
        return Optional.empty();
    }

    @Override
    public synchronized boolean deleteById(long id) {
        List<Product> products = findAll();
        boolean removed = products.removeIf(p -> p.getId() == id);
        if (removed) {
            saveAll(products);
        }
        return removed;
    }

    // Ghi xong file tạm mới thay thế file dữ liệu.
    private void saveAll(List<Product> products) {
        try {
            Files.createDirectories(file.getParent());
            Path temp = file.resolveSibling(file.getFileName() + ".tmp");
            mapper.writerWithDefaultPrettyPrinter().writeValue(temp.toFile(), products);
            Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
