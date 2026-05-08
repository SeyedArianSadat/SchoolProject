package com.school.schoolproject.dto.base;

import jakarta.persistence.Column;

import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseDto extends BaseDto {
    private Long courseId;

    @Column(name = "lesson_name", nullable = false)
    private String lessonName;

    @Column(name = "unit", nullable = false)
    private Integer unit;

    private Long teacherId;

    private List<Long> gradeIds;
}
