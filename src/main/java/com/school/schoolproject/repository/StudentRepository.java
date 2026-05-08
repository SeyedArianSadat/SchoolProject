package com.school.schoolproject.repository;


import com.school.schoolproject.model.entity.Student;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class StudentRepository {
    @PersistenceContext(unitName = "school")
    protected EntityManager em;

    public Student save(Student student) {
        if (student == null) {
            em.persist(student);
            return student;
        } else {
            return em.merge(student);
        }
    }
//    public Student update(Long studentId, Student student) {
//        Student studentToUpdate = em.find(Student.class, studentId);
//        if (studentToUpdate != null) {
//            em.merge(student);
//            return student;
//        }else throw new EntityNotFoundException("Student not found");
//    }

    public void deleteById(Long id) {
        Student student = em.find(Student.class, id);
        if (student != null) {
            em.remove(student);
        }
    }

    public List<Student> findAllStudents() {
        TypedQuery<Student> query = em.createNamedQuery(Student.FIND_ALL, Student.class);
        return query.getResultList();
    }

    public Optional<Student> findStudentByNationalCode(String nationalCode) {
        TypedQuery<Student> query = em.createNamedQuery(Student.FIND_BY_NATIONAL_CODE, Student.class);
        query.setParameter("nationalCode", nationalCode);
        List<Student> studentNationalCodes = query.getResultList();
        return Optional.ofNullable(studentNationalCodes.get(0));
    }

    public Optional<Student> findStudentByName(String name) {
        TypedQuery<Student> query = em.createNamedQuery(Student.FIND_BY_NAME, Student.class);
        query.setParameter("studentName", name);
        List<Student> studentNames = query.getResultList();
        return Optional.ofNullable(studentNames.get(0));
    }

    public Optional<Student> findStudentById(Long id) {
        TypedQuery<Student> query = em.createNamedQuery(Student.FIND_BY_ID, Student.class);
        query.setParameter("studentId", id);
        List<Student> studentIds = query.getResultList();
        return Optional.ofNullable(studentIds.get(0));
    }
}
