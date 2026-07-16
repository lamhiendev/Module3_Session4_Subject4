package com.github.hienlamdev.subject1.dto.response;

import com.github.hienlamdev.subject1.model.CourseStatus;
import com.github.hienlamdev.subject1.repository.InstructorRepository;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CourseCreateRequest {
    @NotBlank(message = "Tên khóa học không được để trống")
    private String title;
    @NotBlank(message = "Trạng thái khóa học không được để trống")
    private CourseStatus status;
    @NotBlank(message = "ID giảng viên không được để trống")
    private Long instructorId;
}
