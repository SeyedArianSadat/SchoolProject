package com.school.schoolproject.model.entity;

import lombok.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@NamedQueries({
        @NamedQuery(name = "User.findAll", query = "SELECT u FROM userEntity u"),
        @NamedQuery(name = "User.findByUsername", query = "SELECT u FROM userEntity u WHERE u.username = :username"),
        @NamedQuery(name = "User.findActiveUsers", query = "SELECT u FROM userEntity u WHERE u.active = true"),
        @NamedQuery(name = "User.findByNationalCode", query = "SELECT u FROM userEntity u WHERE u.nationalCode = :nationalCode"),
        @NamedQuery(name = "User.findById",query = "select u from userEntity u where u.id = :id")
})
@Entity(name = "userEntity")
@Table(name = "users")
public class User extends Base {

    public static final String FIND_BY_USERNAME = "User.findByUsername";
    public static final String FIND_ALL = "User.findAll";
    public static final String FIND_BY_NATIONAL_CODE = "User.findByNationalCode";
    public static final String FIND_ACTIVE_USERS = "User.findActiveUsers";
    public static final String FIND_BY_ID = "User.findById";


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank
    @Size(min = 2, max = 50)
    @Column(name = "username", nullable = false, length = 50, unique = true)
    private String username;

    @NotBlank
    @Size(min = 60, max = 60, message = "هش رمز عبور نامعتبر است")
    @Column(name = "password", nullable = false, length = 60)
    private String password;

    @NotBlank
    @Size(max = 100)
    @Column(name = "first_name", length = 100)
    private String firstName;

    @NotBlank
    @Size(max = 100)
    @Column(name = "last_name", length = 100)
    private String lastName;

    @NotBlank
    @Pattern(regexp = "^09[0-9]{9}$")
    @Column(name = "phone", length = 11)
    private String phone;

    @NotBlank
    @Size(min = 10, max = 10)
    @Column(name = "national_code", length = 10, unique = true)
    private String nationalCode;

    @Column(name = "active")
    private boolean active = true;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private Set<Role> roles = new HashSet<>();
}
