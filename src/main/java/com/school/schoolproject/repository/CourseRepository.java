package com.school.schoolproject.repository;



import com.school.schoolproject.model.entity.Course;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class CourseRepository {
    @PersistenceContext(unitName = "school")
    protected EntityManager em;

    public Course save(Course course) {
        if (course == null) {
            em.persist(course);
            return course;
        } else {
            return em.merge(course);
        }
    }
//    public Course update(Long courseId, Course course) {
//        Course courseToUpdate = em.find(Course.class, courseId);
//        if (courseToUpdate != null) {
//            em.merge(course);
//            return course;
//        }else throw new EntityNotFoundException("Course not found");
//    }
    public void DeleteById(Long id) {
        Course course = em.find(Course.class, id);
        if (course != null) {
            em.remove(course);
        }
    }

    public List<Course> findAllCourse() {
        TypedQuery<Course> query = em.createNamedQuery(Course.COURSE_FIND_ALL, Course.class);
        return query.getResultList();
    }

    public Optional<Course> findByCourseName(String courseName) {
        TypedQuery<Course> query = em.createNamedQuery(Course.COURSE_FIND_BY_NAME, Course.class);
        query.setParameter("courseName", courseName);
        List<Course> courseNames = query.getResultList();
        return Optional.ofNullable(courseNames.get(0));
    }

    public Optional<Course> findByCourseId(Long courseId) {
        TypedQuery<Course> query = em.createNamedQuery(Course.COURSE_FIND_BY_ID, Course.class);
        query.setParameter("courseId", courseId);
        List<Course> courseIds = query.getResultList();
        return Optional.ofNullable(courseIds.get(0));
    }
}
