package com.school.schoolproject.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity(name = "gradeEntity")
@Table(name = "grades")
@NamedQueries({
        @NamedQuery(name = "Grade.findAll", query = "select g from gradeEntity g"),
        @NamedQuery(name = "Grade.findByName", query = "select g from gradeEntity g where g.gradeName= :gradeName"),
        @NamedQuery(name="Grade.findByGradeId",query = "select g from gradeEntity g where g.gradeId= :gradeId")
})

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Grade extends Base {
    public static final String FIND_ALL = "Grade.findAll";
    public static final String FIND_BY_NAME = "Grade.findByName";
    public static final String FIND_BY_ID = "Grade.findById";
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long gradeId;


    @Column(name = "grade_name", nullable = false)
    private String gradeName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "teacher_id", nullable = false)
    private Teacher teacher;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "classroom_id", nullable = false)
    private Classroom classroom;
}
