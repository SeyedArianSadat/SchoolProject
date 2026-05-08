package com.school.schoolproject.dto.base;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDto extends BaseDto {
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

    private Long roleId;
}
