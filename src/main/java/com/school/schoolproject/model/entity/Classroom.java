package com.school.schoolproject.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity(name = "classroomEntity")
@Table(name = "classrooms")
@NamedQueries({
        @NamedQuery(name = "ClassRoom.findAll",query = "select c from classroomEntity c"),
        @NamedQuery(name = "ClassRoom.findById",query = "select c from classroomEntity c where c.classroomId= :classRoom")
})

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Classroom extends Base {
    public static final String FIND_ALL = "Classroom.findAll";
    public static final String FIND_BY_ID = "Classroom.findById";
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long classroomId;

    @Column(name = "capacity", nullable = false)
    private Integer capacity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "teacher_id", nullable = false)
    private Teacher teacher;

    @ManyToMany
    @JoinTable(name = "classroom_student",
            joinColumns = @JoinColumn(name = "classroom_id"),
            inverseJoinColumns = @JoinColumn(name = "student_id"))
    private Set<Student> students = new HashSet<>();

    @OneToMany(mappedBy = "classroom")
    private Set<Grade> grades = new HashSet<>();

}
