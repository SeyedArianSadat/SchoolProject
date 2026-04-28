package com.school.schoolproject.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import lombok.*;


import java.util.HashSet;
import java.util.Set;

@Entity(name = "coursesEntity")
@Table(name = "courses")
@NamedQueries({
        @NamedQuery(name = "Course.findAll", query = "select c from coursesEntity c"),
        @NamedQuery(name = "Course.findById", query = "select c from coursesEntity c where c.courseId= :courseId"),
        @NamedQuery(name = "Course.findByLessonName", query = "select c from coursesEntity c where c.lessonName= :lessonName")

})

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Course extends Base {
    public static final String COURSE_FIND_ALL = "course.findAll";
    public static final String COURSE_FIND_BY_ID = "course.findById";
    public static final String COURSE_FIND_BY_NAME = "course.findByName";

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long courseId;

    @Pattern(regexp = "", message = "Invalid Name")
    @Column(name = "lesson_name", nullable = false)
    private String lessonName;

    @Column(name = "unit", nullable = false)
    private Integer unit;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "teacher_id", nullable = false)
    private Teacher teacher;

    @OneToMany(mappedBy = "course")
    private Set<Grade> grades = new HashSet<>();

}
