package com.school.schoolproject.mapper;

import com.school.schoolproject.dto.base.ClassroomDto;
import com.school.schoolproject.dto.base.CourseDto;
import com.school.schoolproject.model.entity.Classroom;
import com.school.schoolproject.model.entity.Course;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel ="cdi")
public interface CourseMapper {
    @Mapping(source = "teacher.id",target = "teacherId")
    CourseDto CourseToDto(Course course);
    @Mapping(target = "teacher",ignore = true)
    Course CourseToEntity(CourseDto courseDto);

    List<ClassroomDto> ClassroomListToDto(List<Classroom> classrooms);
}
