package com.school.schoolproject.repository;


import com.school.schoolproject.model.entity.User;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class UserRepository{
    @PersistenceContext(unitName = "school")
    protected EntityManager em;

    public User save(User user) {
        if (user == null) {
            em.persist(user);
            return user;
        } else {
            return em.merge(user);
        }
    }
//    public Teacher update(Long teacherId, Teacher teacher) {
//        Attendance attendanceToUpdate = em.find(Attendance.class, teacherId);
//        if (attendanceToUpdate != null) {
//            em.merge(teacher);
//            return teacher;
//        }else throw new EntityNotFoundException("Teacher not found");
//    }
    public void deleteById(Long id) {
        User user = em.find(User.class, id);
        if (user != null) {
            em.remove(user);
        }
    }


    public Optional<User> findByUsername(String username) {
        TypedQuery<User> query = em.createNamedQuery(User.FIND_BY_USERNAME, User.class);
        query.setParameter("username", username);
        List<User> usernames = query.getResultList();
        return Optional.ofNullable(usernames.get(0));
    }

    public Optional<User> findByNationalCode(String nationalCode) {
        TypedQuery<User> query = em.createNamedQuery(User.FIND_BY_NATIONAL_CODE, User.class);
        query.setParameter("nationalCode", nationalCode);
        List<User> usersNationalCodes = query.getResultList();
        return Optional.ofNullable(usersNationalCodes.get(0));
    }

    public List<User> findActiveUsers() {
       TypedQuery<User> query = em.createNamedQuery(User.FIND_ACTIVE_USERS, User.class);
       return query.getResultList();
    }

    public List<User> findAllUsers() {
        TypedQuery<User> query = em.createNamedQuery(User.FIND_ALL, User.class);
        return query.getResultList();
    }
    public Optional<User> findUserById(Long userId) {
        TypedQuery<User> query = em.createNamedQuery(User.FIND_BY_ID, User.class);
        query.setParameter("userId", userId);
        List<User> userIds = query.getResultList();
        return Optional.ofNullable(userIds.get(0));
    }
}
