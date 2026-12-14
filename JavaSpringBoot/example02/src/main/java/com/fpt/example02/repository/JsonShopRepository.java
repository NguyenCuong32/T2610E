package com.fpt.example02.repository;

import com.fpt.example02.entities.ShopData;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.system.ApplicationHome;
import org.springframework.stereotype.Repository;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.function.Function;

@Repository
public class JsonShopRepository implements IShopRepository {
    private final ObjectMapper mapper;
    private final Path file;

    public JsonShopRepository(ObjectMapper mapper, @Value("${app.shop-file}") String path) {
        this.mapper = mapper;
        Path home = new ApplicationHome(JsonShopRepository.class).getDir().toPath();
        if (home.endsWith("target/classes")) {
            home = home.getParent();
        }
        if (home.endsWith("target") && Files.exists(home.resolve("../pom.xml"))) {
            home = home.getParent();
        }
        this.file = home.resolve(path).normalize();
        if (!Files.isRegularFile(file)) {
            throw new IllegalStateException("Không tìm thấy dữ liệu cửa hàng tại " + file);
        }
    }

    @Override
    public synchronized ShopData read() {
        return mapper.readValue(file.toFile(), ShopData.class);
    }

    // Khóa toàn bộ thao tác đọc, thay đổi và ghi trong một tiến trình.
    // Nếu service báo lỗi, bản sao trong bộ nhớ bị bỏ và file gốc vẫn nguyên.
    @Override
    public synchronized <T> T update(Function<ShopData, T> change) {
        ShopData shop = read();
        T result = change.apply(shop);
        Path temp = file.resolveSibling(file.getFileName() + ".tmp");
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(temp.toFile(), shop);
            Files.move(temp, file, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            return result;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
