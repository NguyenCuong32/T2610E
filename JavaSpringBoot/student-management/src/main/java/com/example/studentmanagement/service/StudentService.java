package com.example.studentmanagement.service;

import com.example.studentmanagement.dto.StudentRequest;
import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.exception.ResourceNotFoundException;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repository;
    public StudentService(StudentRepository repository) { this.repository = repository; }
    public List<Student> findAll(String name) { return name == null ? repository.findAll() : repository.findByFullNameContainingIgnoreCase(name); }
    public Student findById(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy học sinh: " + id)); }
    public Student create(StudentRequest r) { return repository.save(new Student(r.fullName(), r.email(), r.dateOfBirth(), r.className())); }
    public Student update(Long id, StudentRequest r) { Student s = findById(id); s.setFullName(r.fullName()); s.setEmail(r.email()); s.setDateOfBirth(r.dateOfBirth()); s.setClassName(r.className()); return repository.save(s); }
    public void delete(Long id) { repository.deleteById(findById(id).getId()); }
}
