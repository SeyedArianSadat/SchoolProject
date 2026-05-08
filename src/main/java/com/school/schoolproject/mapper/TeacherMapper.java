package com.school.schoolproject.mapper;

import com.school.schoolproject.dto.base.TeacherDto;
import com.school.schoolproject.model.entity.Teacher;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "cdi")
public interface TeacherMapper {
    TeacherDto TeacherToDto(Teacher teacher);

    Teacher TeacherToEntity(TeacherDto teacherDto);

    List<Teacher> TeacherListToEntity(List<TeacherDto> teacherDtoList);

    List<TeacherDto> TeacherListToDto(List<Teacher> teacherList);
}
