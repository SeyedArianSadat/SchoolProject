package com.school.schoolproject.service;

import com.school.schoolproject.dto.base.RoleDto;
import com.school.schoolproject.mapper.RoleMapper;
import com.school.schoolproject.model.entity.Role;
import com.school.schoolproject.model.entity.User;
import com.school.schoolproject.model.enums.UserRole;
import com.school.schoolproject.repository.RoleRepository;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
public class RoleService {
    @Inject
    RoleRepository roleRepository;
    @Inject
    RoleMapper roleMapper;

    @Transactional
    public Role save(RoleDto roleDto) {
        log.info("Saving role", roleDto);
        roleRepository.save(roleMapper.RoleToEntity(roleDto));
        log.info("Saved role", roleDto);
        return roleMapper.RoleToEntity(roleDto);
    }

    public void deleteById(Long id) {
        roleRepository.deleteById(id);
    }

    @Transactional
    public List<RoleDto> findByRoleName(String roleName) {
        log.info("Finding role by name", roleName);
        return roleRepository.findByRoleName(roleName).stream()
                .map(roleMapper::RoleToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public Optional<RoleDto> findByUsernameAndRoleName(String username, UserRole roleName) {
        log.info("Finding role by rolename", roleName);
        log.info("Finding role by username", username);
        return roleRepository.findByUsernameAndRoleName(username, roleName).map(roleMapper::RoleToDto);
    }

    @Transactional
    public List<RoleDto> findAllRoles() {
        log.info("Finding all roles");
        return roleRepository.findAll()
                .stream()
                .map(roleMapper::RoleToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public List<RoleDto> findByUser(User user) {
        log.info("Finding role by user", user);
        return roleRepository.findByUser(user)
                .stream()
                .map(roleMapper::RoleToDto)
                .collect(Collectors.toList());
    }
}
