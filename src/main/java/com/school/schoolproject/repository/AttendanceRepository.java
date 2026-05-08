package com.school.schoolproject.repository;

import com.school.schoolproject.model.entity.Attendance;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class AttendanceRepository{
    @PersistenceContext(unitName = "school")
    protected EntityManager em;

    public Attendance save(Attendance attendance) {
        if (attendance == null) {
            em.persist(attendance);
            return attendance;
        } else {
           return em.merge(attendance);
        }
    }
//    public Attendance update(Long attendanceId, Attendance attendance) {
//        Attendance attendanceToUpdate = em.find(Attendance.class, attendanceId);
//        if (attendanceToUpdate != null) {
//            em.merge(attendance);
//            return attendance;
//        }else throw new EntityNotFoundException("Attendance not found");
//    }

    public void DeleteById(Long id) {
        Attendance attendance = em.find(Attendance.class, id);
        if (attendance != null) {
            em.remove(attendance);
        }
    }
    public Optional<Attendance> findById(Long id) {
        Attendance attendance = em.find(Attendance.class, id);
        return Optional.ofNullable(attendance);
    }
    public List<Attendance> findAllAttendances() {
       TypedQuery<Attendance> query = em.createNamedQuery(Attendance.FIND_ALL, Attendance.class);
       return query.getResultList();
    }

    public Optional<Attendance> findAttendanceByDate(LocalDate date) {
        TypedQuery<Attendance> query = em.createNamedQuery(Attendance.FIND_BY_DATE, Attendance.class);
        query.setParameter("date", date);
        List<Attendance> attendanceByDate = query.getResultList();
        return Optional.ofNullable(attendanceByDate.get(0));
    }
}