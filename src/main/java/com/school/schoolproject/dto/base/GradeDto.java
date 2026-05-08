package com.school.schoolproject.dto.base;

import jakarta.persistence.Column;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GradeDto extends BaseDto {
    private Long gradeId;


    @Column(name = "grade_name", nullable = false)
    private String gradeName;

    private Long studentId;
    private Long courseId;
    private Long classroomId;


}
