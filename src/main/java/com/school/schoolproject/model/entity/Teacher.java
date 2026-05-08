package com.school.schoolproject.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity(name = "teacherEntity")
@Table(name = "teachers")
@NamedQueries({
        @NamedQuery(name = "Teacher.findAll", query = "select t from teacherEntity t"),
        @NamedQuery(name = "Teacher.findByName", query = "select t from teacherEntity t where t.teacherName= :teacherName"),
        @NamedQuery(name = "Teacher.findById",query = "select t from teacherEntity t where t.teacherId= :teacherId")
})

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Teacher extends Base {
    public static final String FIND_ALL = "Teacher.findAll";
    public static final String FIND_BY_NAME = "Teacher.findByName";
    public static final String FIND_BY_ID = "Teacher.findById";
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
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

    @OneToMany(mappedBy = "teacher")
    private Set<Classroom> classrooms = new HashSet<>();

    @OneToMany(mappedBy = "teacher")
    private Set<Course> courses = new HashSet<>();
}
