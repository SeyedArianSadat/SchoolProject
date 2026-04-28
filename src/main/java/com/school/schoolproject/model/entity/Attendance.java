package com.school.schoolproject.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity(name = "attendanceEntity")
@Table(name = "attendances")
@NamedQueries({
        @NamedQuery(name = "attendance.findAll", query = "select a from attendanceEntity a"),
        @NamedQuery(name = "attendance.findByDate", query = "select a from attendanceEntity a where a.date= :date")
})

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Attendance extends Base {
    public static final String FIND_ALL = "Attendance.findAll";
    public static final String FIND_BY_DATE = "Attendance.findByDate";
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long attendanceId;

    @Column(name = "date")
    private LocalDate date;

    @Column(name = "status", nullable = false)
    private String status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "classroom_id", nullable = false)
    private Classroom classroom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "grade_id", nullable = false)
    private Grade grade;
}
