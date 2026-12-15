package com.example.studentmanagement.repository;

import com.example.studentmanagement.entity.Student;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.stereotype.Repository;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class StudentRepository {
    private final Path file = Path.of("data", "students.json");
    private final ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

    public synchronized List<Student> findAll() {
        return read();
    }

    public synchronized Optional<Student> findById(Long id) {
        return read().stream().filter(s -> s.getId().equals(id)).findFirst();
    }

    public synchronized List<Student> findByFullNameContainingIgnoreCase(String name) {
        String q = name.toLowerCase();
        return read().stream().filter(s -> s.getFullName().toLowerCase().contains(q)).toList();
    }

    public synchronized Student save(Student student) {
        List<Student> students = read();
        if (student.getId() == null) {
            long next = students.stream().map(Student::getId).mapToLong(Long::longValue).max().orElse(0) + 1;
            student.setId(next);
            students.add(student);
        } else
            students.replaceAll(s -> s.getId().equals(student.getId()) ? student : s);
        write(students);
        return student;
    }

    public synchronized void deleteById(Long id) {
        List<Student> students = read();
        students.removeIf(s -> s.getId().equals(id));
        write(students);
    }

    private List<Student> read() {
        try {
            if (Files.notExists(file))
                return new ArrayList<>();
            return mapper.readValue(file.toFile(), new TypeReference<>() {
            });
        } catch (IOException e) {
            throw new IllegalStateException("Không thể đọc file " + file, e);
        }
    }

    private void write(List<Student> students) {
        try {
            Files.createDirectories(file.getParent());
            mapper.writerWithDefaultPrettyPrinter().writeValue(file.toFile(), students);
        } catch (IOException e) {
            throw new IllegalStateException("Không thể ghi file " + file, e);
        }
    }
}
