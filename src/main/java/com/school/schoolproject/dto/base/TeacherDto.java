package com.school.schoolproject.dto.base;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeacherDto extends BaseDto {
    private Long teacherId;


    @Column(name = "teacher_name", nullable = false)
    private String teacherName;

    @Column(name = "national_code", unique = true)
    @NotBlank
    private String nationalCode;

    @Column(name = "teacher_phone", nullable = false)
    private String teacherPhone;

    @Email
    private String teacherEmail;

    private List<Long> classroomIds;
    private List<Long> courseIds;
}
