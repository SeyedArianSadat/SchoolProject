package com.school.schoolproject.service;

import com.school.schoolproject.dto.base.StudentDto;
import com.school.schoolproject.mapper.StudentMapper;
import com.school.schoolproject.model.entity.Student;
import com.school.schoolproject.repository.StudentRepository;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
public class StudentService {
    @Inject
    private StudentRepository studentRepository;

    @Inject
    private StudentMapper studentMapper;

    @Transactional
    public Student save(StudentDto studentDto) {
        log.info("Saving student", studentDto);
        studentRepository.save(studentMapper.StudentToEntity(studentDto));
        log.info("student saved successfully", studentDto);
        return studentMapper.StudentToEntity(studentDto);
    }
    public void deleteById(Long id) {
        log.info("Deleting student", id);
        studentRepository.deleteById(id);
        log.info("student deleted successfully", id);

    }
    @Transactional
    public List<StudentDto> findAllStudents() {
        return studentRepository.findAllStudents()
                .stream()
                .map(studentMapper::StudentToDto)
                .collect(Collectors.toList());

    }
    @Transactional
    public Optional<StudentDto> findStudentById(Long id) {
        log.info("Finding student by id", id);
        return studentRepository.findStudentById(id).map(studentMapper::StudentToDto);
    }
    @Transactional
    public Optional<StudentDto> findStudentByName(String studentName) {
        log.info("Finding student by name", studentName);
        return studentRepository.findStudentByName(studentName).map(studentMapper::StudentToDto);
    }
    @Transactional
    public Optional<StudentDto> findByNationalCode(String nationalCode) {
        log.info("Finding student by nationalCode", nationalCode);
        return studentRepository.findStudentByNationalCode(nationalCode).map(studentMapper::StudentToDto);
    }
}
