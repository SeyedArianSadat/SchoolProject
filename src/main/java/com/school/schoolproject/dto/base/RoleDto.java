package com.school.schoolproject.dto.base;

import com.school.schoolproject.model.enums.UserRole;
import jakarta.persistence.Column;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoleDto extends BaseDto {
    private Long id;

    @Column(nullable = false, length = 30)
    private UserRole role;

    private List<Long> userIds;
}
