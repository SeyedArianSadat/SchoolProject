package com.school.schoolproject.repository;


import com.school.schoolproject.model.entity.Grade;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class GradeRepository {
    @PersistenceContext(unitName = "school")
    protected EntityManager em;

    public Grade save(Grade grade) {
        if (grade == null) {
            em.persist(grade);
            return grade;
        } else {
            return em.merge(grade);
        }
    }

//    public Grade update(Long gradeId, Grade grade) {
//        Grade gradeToUpdate = em.find(Grade.class, gradeId);
//        if (gradeToUpdate != null) {
//            em.merge(grade);
//            return grade;
//        } else throw new EntityNotFoundException("Grade not found");
//    }

    public void deleteById(Long id) {
        Grade grade = em.find(Grade.class, id);
        if (grade != null) {
            em.remove(grade);
        }
    }

    public List<Grade> findAllGrade() {
        TypedQuery<Grade> query = em.createNamedQuery(Grade.FIND_ALL, Grade.class);
        return query.getResultList();
    }

    public Optional<Grade> findByGradeName(String gradeName) {
        TypedQuery<Grade> query = em.createNamedQuery(Grade.FIND_BY_NAME, Grade.class);
        query.setParameter("gradeName", gradeName);
        List<Grade> gradeNames = query.getResultList();
        return Optional.ofNullable(gradeNames.get(0));
    }

    public Optional<Grade> findByGradeId(Long gradeId) {
        TypedQuery<Grade> query = em.createNamedQuery(Grade.FIND_BY_ID, Grade.class);
        query.setParameter("gradeId", gradeId);
        List<Grade> gradeIds = query.getResultList();
        return Optional.ofNullable(gradeIds.get(0));
    }
}
