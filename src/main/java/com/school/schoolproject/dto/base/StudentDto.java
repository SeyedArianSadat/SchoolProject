package com.school.schoolproject.dto.base;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentDto extends BaseDto {
    private Long id;

    @Column(name = "national_code", unique = true, length = 10)
    @NotBlank
    private String nationalCode;

    @Column(name = "student_code", unique = true, length = 20)
    @NotBlank
    private String studentCode;

    @Pattern(regexp = "", message = "Invalid Name")
    @Column(name = "name", nullable = false)
    private String name;


    @Column(name = "family", nullable = false)
    private String family;

    @Column(name = "address")
    private String address;

    private List<Long> classroomIds;
    private List<Long> gradeIds;
    private List<Long> attendanceIds;
    private List<Long> paymentIds;
}
