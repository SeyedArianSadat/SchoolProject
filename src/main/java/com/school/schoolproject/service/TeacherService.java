package com.school.schoolproject.service;

import com.school.schoolproject.dto.base.TeacherDto;
import com.school.schoolproject.mapper.TeacherMapper;
import com.school.schoolproject.model.entity.Teacher;
import com.school.schoolproject.repository.TeacherRepository;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
public class TeacherService {
    @Inject
    TeacherRepository teacherRepository;
    @Inject
    TeacherMapper teacherMapper;

    @Transactional
    public Teacher save(TeacherDto teacherDto) {
        log.info("saving teacher", teacherDto);
        teacherRepository.save(teacherMapper.TeacherToEntity(teacherDto));
        log.info("saved teacher ", teacherDto);
        return teacherMapper.TeacherToEntity(teacherDto);
    }

    public void deleteById(Long id) {
        teacherRepository.deleteById(id);
    }

    @Transactional
    public List<TeacherDto> findAll() {
        return teacherRepository.findAllTeachers()
                .stream()
                .map(teacherMapper::TeacherToDto)
                .collect(Collectors.toList());

    }

    @Transactional
    public Optional<TeacherDto> findByName(String teacherName) {
        log.info("Finding teacher by name", teacherName);
        return teacherRepository.findByName(teacherName).map(teacherMapper::TeacherToDto);
    }

    @Transactional
    public Optional<TeacherDto> findById(Long id) {
        log.info("Finding teacher by id", id);
        return teacherRepository.findTeacherById(id).map(teacherMapper::TeacherToDto);
    }
}
