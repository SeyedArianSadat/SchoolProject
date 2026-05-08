package com.school.schoolproject.mapper;

import com.school.schoolproject.dto.base.RoleDto;
import com.school.schoolproject.model.entity.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel ="cdi")
public interface RoleMapper {
    @Mapping(source = "user.id",target="userId")
    RoleDto RoleToDto(Role role);
    @Mapping(target = "user",ignore = true)
    Role RoleToEntity(RoleDto roleDto);
}
