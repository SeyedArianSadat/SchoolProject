package com.school.schoolproject.dto.base;

import jakarta.persistence.Column;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClassroomDto extends BaseDto {

    private Long classroomId;

    @Column(name = "capacity", nullable = false)
    private Integer capacity;

    private Long teacherId;

    private List<Long> gradeIds;

    private List<Long> studentIds;
}
