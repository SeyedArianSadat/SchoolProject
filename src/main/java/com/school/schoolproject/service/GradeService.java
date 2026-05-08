package com.school.schoolproject.service;

import com.school.schoolproject.dto.base.GradeDto;
import com.school.schoolproject.mapper.GradeMapper;
import com.school.schoolproject.model.entity.Grade;
import com.school.schoolproject.repository.GradeRepository;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
public class GradeService {
    @Inject
    GradeRepository gradeRepository;
    @Inject
    GradeMapper gradeMapper;

    @Transactional
    public Grade save(GradeDto gradeDto) {
        log.info("Saving grade", gradeDto);
        gradeRepository.save(gradeMapper.GradeToEntity(gradeDto));
        log.info("Saved grade", gradeDto);
        return gradeMapper.GradeToEntity(gradeDto);
    }
//
//    @Transactional
//    public Grade update(Long gradeId, GradeDto gradeDto) {
//        log.info("updating Grade", gradeDto);
//        Optional<Grade> grade = gradeRepository.findByGradeId(gradeId);
//        if (grade.isPresent()) {
//            return gradeRepository.update(gradeId, gradeMapper.GradeToEntity(gradeDto));
//        } else throw new EntityNotFoundException("Grade not found");
//    }

    public void deleteById(Long id) {
        gradeRepository.deleteById(id);
    }

    public List<GradeDto> findAllGrades() {
        log.info("findAllGrades");
        return gradeRepository.findAllGrade()
                .stream()
                .map(gradeMapper::GradeToDto)
                .collect(Collectors.toList());
    }

    public Optional<GradeDto> findByName(String gradeName) {
        log.info("findGradeByName", gradeName);
        return gradeRepository.findByGradeName(gradeName).map(gradeMapper::GradeToDto);
    }

    public Optional<GradeDto> findById(Long gradeId) {
        log.info("findGradeById", gradeId);
        return gradeRepository.findByGradeId(gradeId).map(gradeMapper::GradeToDto);
    }
}
