package com.school.schoolproject.repository;

import com.school.schoolproject.model.entity.Teacher;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;


import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class TeacherRepository {
    @PersistenceContext(unitName = "school")
    protected EntityManager em;

    public Teacher save(Teacher teacher) {
        if (teacher == null) {
            em.persist(teacher);
            return teacher;
        } else {
            return em.merge(teacher);
        }
    }

//    public Teacher update(Long teacherId, Teacher teacher) {
//        Teacher attendanceToUpdate = em.find(Teacher.class, teacherId);
//        if (attendanceToUpdate != null) {
//            em.merge(teacher);
//            return teacher;
//        } else throw new EntityNotFoundException("Teacher not found");
//    }

    public void deleteById(Long id) {
        Teacher teacher = em.find(Teacher.class, id);
        if (teacher != null) {
            em.remove(teacher);
        }
    }

    public List<Teacher> findAllTeachers() {
        TypedQuery<Teacher> query = em.createNamedQuery("Teacher.findAll", Teacher.class);
        return query.getResultList();
    }

    public Optional<Teacher> findByName(String teacherName) {
        TypedQuery<Teacher> query = em.createNamedQuery(Teacher.FIND_BY_NAME, Teacher.class);
        query.setParameter("teacherName", teacherName);
        List<Teacher> teachers = query.getResultList();
        return Optional.ofNullable(teachers.get(0));
    }

    public Optional<Teacher> findTeacherById(Long teacherId) {
        TypedQuery<Teacher> query = em.createNamedQuery(Teacher.FIND_BY_ID, Teacher.class);
        query.setParameter("teacherId", teacherId);
        List<Teacher> teacherIds = query.getResultList();
        return Optional.ofNullable(teacherIds.get(0));
    }
}
