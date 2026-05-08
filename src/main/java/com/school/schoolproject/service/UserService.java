package com.school.schoolproject.service;

import com.school.schoolproject.dto.base.UserDto;
import com.school.schoolproject.mapper.UserMapper;
import com.school.schoolproject.model.entity.User;
import com.school.schoolproject.repository.UserRepository;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
public class UserService {
    @Inject
    UserRepository userRepository;
    @Inject
    UserMapper userMapper;

    @Transactional
    public User save(UserDto userDto) {
        log.info("Saving user", userDto);
        userRepository.save(userMapper.UserToEntity(userDto));
        log.info("Saved user", userDto);
        return userMapper.UserToEntity(userDto);
    }

    public void deleteById(Long id) {
        log.info("Deleting user by id", id);
        userRepository.deleteById(id);
    }

    @Transactional
    public Optional<UserDto> findUserByUsername(String username) {
        log.info("Finding user by name", username);
        return userRepository.findByUsername(username).map(userMapper::UserToDto);
    }

    @Transactional
    public Optional<UserDto> findByNationalCode(String nationalCode) {
        log.info("Finding user by NationalCode", nationalCode);
        return userRepository.findByNationalCode(nationalCode).map(userMapper::UserToDto);
    }

    @Transactional
    public List<UserDto> findAllUsers() {
        log.info("Finding all users");
        return userRepository.findAllUsers()
                .stream()
                .map(userMapper::UserToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public List<UserDto> findActiveUsers() {
        log.info("Finding active users");
        return userRepository.findActiveUsers()
                .stream()
                .map(userMapper::UserToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public Optional<UserDto> findUserById(Long id) {
        log.info("Finding user by id", id);
        return userRepository.findUserById(id).map(userMapper::UserToDto);
    }
}
