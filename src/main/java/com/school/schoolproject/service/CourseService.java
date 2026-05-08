package com.school.schoolproject.service;


import com.school.schoolproject.dto.base.CourseDto;
import com.school.schoolproject.mapper.CourseMapper;
import com.school.schoolproject.model.entity.Course;
import com.school.schoolproject.repository.CourseRepository;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
public class CourseService {
    @Inject
    CourseRepository courseRepository;
    @Inject
    CourseMapper courseMapper;

    @Transactional
    public Course saveCourse(CourseDto courseDto) {
        log.info("saving course", courseDto);
        courseRepository.save(courseMapper.CourseToEntity(courseDto));
        log.info("saved course ", courseDto);
        return courseMapper.CourseToEntity(courseDto);
    }
//    @Transactional
//    public Course update(Long courseId, CourseDto courseDto) {
//        log.info("updating course", courseDto);
//        Optional<Course> course =courseRepository.findByCourseId(courseId);
//        if (course.isPresent()) {
//            return courseRepository.update(courseId, courseMapper.CourseToEntity(courseDto));
//        }else throw new EntityNotFoundException("Course not found");
//    }

    public void deleteById(Long id) {
        log.info("deleting course", id);
        courseRepository.DeleteById(id);
    }

    @Transactional
    public List<CourseDto> findAllCourses() {
        log.info("finding all courses");
        return courseRepository.findAllCourse()
                .stream()
                .map(courseMapper::CourseToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public Optional<CourseDto> findCourseById(Long courseId) {
        log.info("finding course By Id", courseId);
        return courseRepository.findByCourseId(courseId).map(courseMapper::CourseToDto);

    }

    @Transactional
    public Optional<CourseDto> findCourseByName(String courseName) {
        log.info("finding course By Name", courseName);
        return courseRepository.findByCourseName(courseName).map(courseMapper::CourseToDto);
    }


}
