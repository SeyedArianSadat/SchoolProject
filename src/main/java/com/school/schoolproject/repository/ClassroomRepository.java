package com.school.schoolproject.repository;




import com.school.schoolproject.model.entity.Classroom;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ClassroomRepository {
    @PersistenceContext(unitName = "school")
    protected EntityManager em;

    public Classroom save(Classroom classroom) {
        if (classroom == null) {
            em.persist(classroom);
            return classroom;
        } else {
            return em.merge(classroom);
        }
    }
//    public Classroom update(Long ClassroomId,Classroom classroom) {
//        Attendance attendanceToUpdate = em.find(Attendance.class, ClassroomId);
//        if (attendanceToUpdate != null) {
//            em.merge(classroom);
//            return classroom;
//        }else throw new EntityNotFoundException("classroom not found");
//    }

    public void DeleteById(Long id) {
        Classroom classroom = em.find(Classroom.class, id);
        if (classroom != null) {
            em.remove(classroom);
        }
    }

    public Optional<Classroom> findById(Long id) {
        Classroom classroom = em.find(Classroom.class, id);
        return Optional.ofNullable(classroom);
    }

    public List<Classroom> findAllClassroom() {
        TypedQuery<Classroom> query = em.createNamedQuery(Classroom.FIND_ALL, Classroom.class);
        return query.getResultList();
    }
}
