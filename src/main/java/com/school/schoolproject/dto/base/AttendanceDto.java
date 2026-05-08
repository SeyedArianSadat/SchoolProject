package com.school.schoolproject.dto.base;

import jakarta.persistence.Column;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AttendanceDto extends BaseDto {
    private Long attendanceId;

    @Column(name = "date")
    private LocalDate date;

    @Column(name = "status", nullable = false)
    private String status;

    private Long studentId;
    private Long classroomId;
    private Long gradeId;

}
