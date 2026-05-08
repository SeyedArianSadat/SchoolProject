package com.school.schoolproject.service;

import com.school.schoolproject.dto.base.AttendanceDto;
import com.school.schoolproject.mapper.AttendanceMapper;
import com.school.schoolproject.model.entity.Attendance;
import com.school.schoolproject.repository.AttendanceRepository;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
public class AttendanceService {
    @Inject
    AttendanceRepository attendanceRepository;

    @Inject
    AttendanceMapper attendanceMapper;

    @Transactional
    public Attendance save(AttendanceDto attendanceDto) {
        log.info("saving attendance", attendanceDto);
        attendanceRepository.save(attendanceMapper.AttendanceToEntity(attendanceDto));
        log.info("saved attendance ", attendanceDto);
        return attendanceMapper.AttendanceToEntity(attendanceDto);
    }
//    @Transactional
//    public Attendance update(Long attendanceId, AttendanceDto attendanceDto) {
//        log.info("updating attendance", attendanceDto);
//        Optional<Attendance> attendance = attendanceRepository.findById(attendanceId);
//        if (attendance.isPresent()) {
//            return attendanceRepository.update(attendanceId, attendanceMapper.AttendanceToEntity(attendanceDto));
//        }else throw new EntityNotFoundException("Attendance not found");
//    }
    public void deleteById(Long id) {
        log.info("deleting attendance", id);
        attendanceRepository.DeleteById(id);
    }

    @Transactional
    public List<AttendanceDto> findAllAttendance() {
        log.info("finding all attendance");
        return attendanceRepository.findAllAttendances()
                .stream()
                .map(attendanceMapper::AttendanceToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public Optional<AttendanceDto> findAttendanceById(Long attendanceId) {
        log.info("finding attendance by id", attendanceId);
        return attendanceRepository.findById(attendanceId).map(attendanceMapper::AttendanceToDto);
    }

    @Transactional
    public Optional<AttendanceDto> findAttendanceByDate(LocalDate attendanceDate) {
        log.info("finding attendance by date", attendanceDate);
        return attendanceRepository.findAttendanceByDate(attendanceDate).map(attendanceMapper::AttendanceToDto);
    }
}
