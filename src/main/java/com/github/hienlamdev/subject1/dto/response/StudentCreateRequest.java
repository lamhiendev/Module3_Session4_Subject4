package com.github.hienlamdev.subject1.dto.response;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class StudentCreateRequest {
    @NotBlank(message = "Tên sinh viên không được để trống")
    private String name;
    @NotBlank(message = "Email sinh viên không được để trống")
    @Email(message = "Email không đúng định dạng")
    private String email;
}
