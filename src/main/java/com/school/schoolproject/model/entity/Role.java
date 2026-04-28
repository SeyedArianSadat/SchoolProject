package com.school.schoolproject.model.entity;


import com.school.schoolproject.model.enums.UserRole;
import jakarta.persistence.*;
import lombok.*;


@Entity(name = "roleEntity")
@Table(name = "roles")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@NamedQueries({
        @NamedQuery(name = "Role.findByUser", query = "SELECT r FROM roleEntity r WHERE r.user = :user"),
        @NamedQuery(name = "Role.findByUsernameAndRoleName", query = "SELECT r FROM roleEntity r WHERE r.user.username = :username AND r.role = :roleName"),
        @NamedQuery(name = "Role.findByRoleName", query = "SELECT r FROM roleEntity r WHERE r.role = :roleName"),
        @NamedQuery(name = "Role.findAll", query = "SELECT r FROM roleEntity r ORDER BY r.id"),
        @NamedQuery(name = "Role.countAll", query = "SELECT COUNT(r) FROM roleEntity r")
})
public class Role extends Base {

    public static final String FIND_BY_USER = "Role.findByUser";
    public static final String FIND_BY_USERNAME_AND_ROLE_NAME = "Role.findByUsernameAndRoleName";
    public static final String FIND_BY_ROLE_NAME = "Role.findByRoleName";
    public static final String FIND_ALL = "Role.findAll";
    public static final String COUNT_ALL = "Role.countAll";

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private UserRole role;


    public String getRoleName() {
        return role != null ? role.name() : null;
    }

    public String getRoleTitle() {
        return role != null ? role.getTitle() : null;
    }
}
