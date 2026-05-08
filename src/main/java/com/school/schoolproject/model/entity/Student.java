package com.school.schoolproject.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;


import java.util.HashSet;
import java.util.Set;

@Entity(name = "studentEntity")
@Table(name = "students")
@NamedQueries({
        @NamedQuery(name = "Student.findAll", query = "SELECT s FROM studentEntity s"),
        @NamedQuery(name = "Student.findByNationalCode", query = "select s from studentEntity s where s.nationalCode = :nationalCode"),
        @NamedQuery(name = "Student.findByName", query = "select s from studentEntity s where s.name= :name"),
        @NamedQuery(name="student.findById",query = "select s from studentEntity s where s.id= :id")
})

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Student extends Base {
    public static final String FIND_BY_NATIONAL_CODE = "Student.findByNationalCode";
    public static final String FIND_ALL = "Student.findAll";
    public static final String FIND_BY_NAME = "Student.findByName";
    public static final String FIND_BY_ID = "Student.findById";
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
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

    @ManyToMany(mappedBy = "students")
    private Set<Classroom> classrooms = new HashSet<>();

    @OneToMany(mappedBy = "student")
    private Set<Grade> grades = new HashSet<>();

    @OneToMany(mappedBy = "attendance")
    private Set<Attendance> attendances = new HashSet<>();

    @OneToMany(mappedBy = "student")
    private Set<Payment> payments = new HashSet<>();
}
