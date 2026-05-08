package com.school.schoolproject.service;

import com.school.schoolproject.dto.base.ClassroomDto;
import com.school.schoolproject.mapper.ClassroomMapper;
import com.school.schoolproject.model.entity.Classroom;
import com.school.schoolproject.repository.ClassroomRepository;

import jakarta.inject.Inject;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
public class ClassroomService {
    @Inject
    ClassroomRepository classroomRepository;

    @Inject
    ClassroomMapper classroomMapper;

    @Transactional
    public Classroom save(ClassroomDto classroomDto) {
        log.info("saving classroom", classroomDto);
        classroomRepository.save(classroomMapper.ClassroomToEntity(classroomDto));
        log.info("saved classroom ", classroomDto);
        return classroomMapper.ClassroomToEntity(classroomDto);
    }

//    @Transactional
//    public Classroom update(Long classroomId, ClassroomDto classroomDto) {
//        log.info("updating classroom", classroomDto);
//        Optional<Classroom> classroom = classroomRepository.findById(classroomId);
//        if (classroom.isPresent()) {
//            return classroomRepository.update(classroomId, classroomMapper.ClassroomToEntity(classroomDto));
//        } else throw new EntityNotFoundException("classroom not found");
//    }

    public void deleteById(Long id) {
        log.info("deleting classroom", id);
        classroomRepository.DeleteById(id);
    }

    @Transactional
    public List<ClassroomDto> findAllClassroom() {
        log.info("finding all classroom");
        return classroomRepository.findAllClassroom()
                .stream()
                .map(classroomMapper::ClassroomToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public Optional<ClassroomDto> findClassroomById(Long id) {
        log.info("finding classroom by id", id);
        return classroomRepository.findById(id).map(classroomMapper::ClassroomToDto);
    }
}
