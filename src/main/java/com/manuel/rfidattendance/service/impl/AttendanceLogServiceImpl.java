package com.manuel.rfidattendance.service.impl;

import com.manuel.rfidattendance.dto.AttendanceLogDTO;
import com.manuel.rfidattendance.entity.AttendanceLog;
import com.manuel.rfidattendance.entity.Rfid;
import com.manuel.rfidattendance.entity.Student;
import com.manuel.rfidattendance.repository.AttendanceLogRepository;
import com.manuel.rfidattendance.response.AttendanceLogResponse;
import com.manuel.rfidattendance.response.StudentResponse;
import com.manuel.rfidattendance.service.AttendanceLogService;
import com.manuel.rfidattendance.service.RfidService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AttendanceLogServiceImpl implements AttendanceLogService {
    private final AttendanceLogRepository repository;
    private final RfidService rfidService;

    @Override
    public String addAttendanceLog(AttendanceLogDTO attendanceLogDTO) {
        if (repository.findByRfidCodeAndTimeOutIsNotNull(attendanceLogDTO.rfidCode()).isPresent())
            return "";

        String x = clockOut(attendanceLogDTO);
        if (x != null) return x;

        AttendanceLog attendanceLog = new AttendanceLog();
        attendanceLog.setRfidCode(attendanceLogDTO.rfidCode());
        attendanceLog.setTimeIn(LocalDateTime.now());

        repository.save(attendanceLog);
        return "Attendance logged successfully";
    }

    private String clockOut(AttendanceLogDTO attendanceLogDTO) {
        LocalDateTime startOfDay = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0).withNano(0);
        LocalDateTime endOfDay = LocalDateTime.now().withHour(23).withMinute(59).withSecond(59).withNano(999999999);

        Optional<AttendanceLog> attendanceLogEntry = repository.findByRfidCodeEqualsAndTimeInBetweenAndTimeOutIsNull(
                attendanceLogDTO.rfidCode(),
                startOfDay,
                endOfDay
        );

        if (attendanceLogEntry.isPresent()) {
            attendanceLogEntry.get().setTimeOut(LocalDateTime.now());
            repository.save(attendanceLogEntry.get());
            return "Timed out";
        }
        return null;
    }

    @Override
    public AttendanceLog updateAttendanceLog(AttendanceLogDTO attendanceLogDTO) {
        AttendanceLog attendanceLog = repository.findAttendanceLogsByRfidCodeAndDateOfAttendanceEqualsAndTimeOutIsNull(
                attendanceLogDTO.rfidCode(), attendanceLogDTO.timeIn()).orElseThrow();
        attendanceLog.setTimeOut(LocalDateTime.now());
        return repository.save(attendanceLog);
    }

    @Override
    public List<AttendanceLogResponse> getAttendanceLogs() {
        List<AttendanceLog> attendanceLogs = repository.findAll();
        return attendanceLogs.stream()
                .map(attendanceLog -> {
                    Student student = getRfid(attendanceLog.getRfidCode());
                    return AttendanceLogResponse.builder()
                        .id(attendanceLog.getId())
                        .rfidCode(attendanceLog.getRfidCode())
                        .studentFirstName(student.getFirstName())
                        .studentLastName(student.getLastName())
                        .studentEmail(student.getEmail())
                        .timeIn(attendanceLog.getTimeIn())
                        .timeOut(attendanceLog.getTimeOut())
                        .build();
                })
                .toList();
    }

    @Override
    public AttendanceLogResponse getAttendanceLog(Long id) {
        AttendanceLog attendanceLog = repository.findById(id).orElseThrow(
                () -> new RuntimeException("Attendance log not found with ID: " + id)
        );

        Student student = getRfid(attendanceLog.getRfidCode());
        return AttendanceLogResponse.builder()
                .id(attendanceLog.getId())
                .rfidCode(attendanceLog.getRfidCode())
                .studentFirstName(student.getFirstName())
                .studentLastName(student.getLastName())
                .studentEmail(student.getEmail())
                .timeIn(attendanceLog.getTimeIn())
                .timeOut(attendanceLog.getTimeOut())
                .build();
    }

    private Student getRfid(String rfidCode){
        return rfidService.getRfidByCode(rfidCode).getStudent();
    }
}
