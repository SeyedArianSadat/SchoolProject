package com.school.schoolproject.mapper;

import com.school.schoolproject.dto.base.ClassroomDto;
import com.school.schoolproject.model.entity.Classroom;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel ="cdi")
public interface ClassroomMapper {
    @Mapping(source = "teacher.id",target = "teacherId")
    ClassroomDto ClassroomToDto(Classroom classroom);
    @Mapping(target = "classroom",ignore = true)
    Classroom ClassroomToEntity(ClassroomDto classroomDto);

    List<ClassroomDto> ClassroomListToDto(List<Classroom> classrooms);
}
