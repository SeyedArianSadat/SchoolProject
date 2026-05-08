package com.school.schoolproject.mapper;

import com.school.schoolproject.dto.base.StudentDto;
import com.school.schoolproject.model.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel ="cdi")
public interface StudentMapper {

    StudentDto StudentToDto(Student student);

    Student StudentToEntity(StudentDto studentDto);

    List<StudentDto> StudentListToDto(List<Student> studentList);

    List<Student> StudentListToEntity(List<StudentDto> studentDtoList);
}
