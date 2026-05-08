package com.school.schoolproject.mapper;

import com.school.schoolproject.dto.base.GradeDto;
import com.school.schoolproject.model.entity.Grade;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "cdi")
public interface GradeMapper {
    @Mapping(source = "student.id", target = "studentId")
    @Mapping(source = "teacher.id", target = "teacherId")
    @Mapping(source = "classroom.id", target = "classroomId")
    GradeDto GradeToDto(Grade grade);

    @Mapping(target = "student", ignore = true)
    @Mapping(target = "teacher", ignore = true)
    @Mapping(target = "classroom", ignore = true)
    Grade GradeToEntity(GradeDto gradeDto);
}
