package com.example.studentmanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public record StudentRequest(
                @NotBlank(message = "Họ tên không được để trống") String fullName,
                @NotBlank @Email(message = "Email không hợp lệ") String email,
                LocalDate dateOfBirth,
                @NotBlank(message = "Lớp không được để trống") String className) {
}
