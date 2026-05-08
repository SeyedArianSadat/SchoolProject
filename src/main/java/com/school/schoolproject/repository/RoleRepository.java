package com.school.schoolproject.repository;


import com.school.schoolproject.model.entity.Role;
import com.school.schoolproject.model.entity.User;
import com.school.schoolproject.model.enums.UserRole;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.*;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class RoleRepository {
    @PersistenceContext(unitName = "school")
    protected EntityManager em;

    public Role save(Role role) {
        if (role == null) {
            em.persist(role);
            return role;
        } else {
            return em.merge(role);
        }
    }
//    public Role update(Long roleId, Role role) {
//        Role roleToUpdate = em.find(Role.class, roleId);
//        if (roleToUpdate != null) {
//            em.merge(role);
//            return role;
//        }else throw new EntityNotFoundException("Role not found");
//    }

    public void deleteById(Long id) {
        Role role = em.find(Role.class, id);
        if (role != null) {
            em.remove(role);
        }
    }

    public List<Role> findAll() {
        TypedQuery<Role> query = em.createNamedQuery(Role.FIND_ALL, Role.class);
        return query.getResultList();
    }

    public List<Role> findByUser(User user) {
        TypedQuery<Role> query = em.createNamedQuery(Role.FIND_BY_USER, Role.class);
        query.setParameter("user", user);
        List<Role> roles = query.getResultList();
        return roles;

    }

    public Optional<Role> findByUsernameAndRoleName(String username, UserRole roleName) {
        em.createNamedQuery(Role.FIND_BY_USERNAME_AND_ROLE_NAME, Role.class);
        Query query = em.createNamedQuery(Role.FIND_BY_USERNAME_AND_ROLE_NAME, Role.class);
        query.setParameter("username", username);
        query.setParameter("roleName", roleName);
        List<Role> roleUsernameRoleName = query.getResultList();
        if (roleUsernameRoleName.isEmpty()) {
            return Optional.empty();
        } else {
            return Optional.ofNullable(roleUsernameRoleName.get(0));
        }

    }

    public List<Role> findByRoleName(String roleName) {
        TypedQuery<Role> query = em.createNamedQuery(Role.FIND_BY_ROLE_NAME, Role.class);
        query.setParameter("roleName", roleName);
        return query.getResultList();
    }


}
