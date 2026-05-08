package com.school.schoolproject.mapper;

import com.school.schoolproject.dto.base.AttendanceDto;
import com.school.schoolproject.model.entity.Attendance;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel ="cdi")
public interface AttendanceMapper {
    @Mapping(source="student.id",target = "studentId")
    @Mapping(source="classroom.id",target = "classroomId")
    @Mapping(source="grade.id",target = "gradeId")
    AttendanceDto AttendanceToDto(Attendance attendance);

    @Mapping(target = "student",ignore = true)
    @Mapping(target = "classroom",ignore = true)
    @Mapping(target = "grade",ignore = true)
    Attendance AttendanceToEntity(AttendanceDto attendanceDto);
}
