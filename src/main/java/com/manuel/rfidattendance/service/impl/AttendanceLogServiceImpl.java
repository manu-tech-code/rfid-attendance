package com.manuel.rfidattendance.service.impl;

import com.manuel.rfidattendance.dto.AttendanceLogDTO;
import com.manuel.rfidattendance.entity.AttendanceLog;
import com.manuel.rfidattendance.entity.Student;
import com.manuel.rfidattendance.repository.AttendanceLogRepository;
import com.manuel.rfidattendance.response.AttendanceLogResponse;
import com.manuel.rfidattendance.response.BusLocationMessage;
import com.manuel.rfidattendance.service.AttendanceLogService;
import com.manuel.rfidattendance.service.RfidService;
import com.manuel.rfidattendance.service.SMSService;
import com.manuel.rfidattendance.service.WebSocketService;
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
    private final SMSService smsService;
    private final WebSocketService webSocketService;

    @Override
    public String addAttendanceLog(AttendanceLogDTO attendanceLogDTO) {
        LocalDateTime startOfDay = LocalDateTime.now()
                .withHour(0).withMinute(0).withSecond(0).withNano(0);
        LocalDateTime endOfDay = LocalDateTime.now()
                .withHour(23).withMinute(59).withSecond(59).withNano(999999999);

        // Find today's open attendance log (no timeout yet)
        Optional<AttendanceLog> openLog = repository.findByRfidCodeEqualsAndTimeInBetweenAndTimeOutIsNull(
                attendanceLogDTO.rfidCode(),
                startOfDay,
                endOfDay
        );

        if (openLog.isPresent()) {
            // 👉 Clock out
            AttendanceLog attendanceLog = openLog.get();
            attendanceLog.setTimeOut(LocalDateTime.now());
            attendanceLog.setLatitude(attendanceLogDTO.latitude());
            attendanceLog.setLongitude(attendanceLogDTO.longitude());
            repository.save(attendanceLog);

            sendSMS(attendanceLogDTO);
            broadcastLocation(attendanceLogDTO);


            return "Clocked Out Successfully";
        } else {
            // 👉 Clock in (start a new record)
            AttendanceLog attendanceLog = new AttendanceLog();
            attendanceLog.setRfidCode(attendanceLogDTO.rfidCode());
            attendanceLog.setTimeIn(LocalDateTime.now());
            attendanceLog.setLatitude(attendanceLogDTO.latitude());
            attendanceLog.setLongitude(attendanceLogDTO.longitude());
            repository.save(attendanceLog);

            sendSMS(attendanceLogDTO);
            broadcastLocation(attendanceLogDTO);

            return "Attendance Logged Successfully";
        }
    }

    private void broadcastLocation(AttendanceLogDTO attendanceLogDTO) {
        webSocketService.broadcastBusLocation(BusLocationMessage.builder()
                .latitude(attendanceLogDTO.latitude())
                .longitude(attendanceLogDTO.longitude())
                .build());
    }

    private void sendSMS(AttendanceLogDTO attendanceLogDTO) {
        smsService.sendSMS(
                attendanceLogDTO.longitude(),
                attendanceLogDTO.latitude(),
                getRfid(attendanceLogDTO.rfidCode()).getPhoneNumber()
        );
    }

//    @Override
//    public String addAttendanceLog(AttendanceLogDTO attendanceLogDTO) {
//        if (repository.findByRfidCodeEqualsAndTimeOutIsNotNull(attendanceLogDTO.rfidCode()).isPresent())
//            return "";
//
//        String clockedOut = clockOut(attendanceLogDTO);
//        if (clockedOut != null) return clockedOut;
//
//        AttendanceLog attendanceLog = new AttendanceLog();
//        attendanceLog.setRfidCode(attendanceLogDTO.rfidCode());
//        attendanceLog.setTimeIn(LocalDateTime.now());
//        attendanceLog.setLatitude(attendanceLogDTO.latitude());
//        attendanceLog.setLongitude(attendanceLogDTO.longitude());
//
//        repository.save(attendanceLog);
//
////        smsService.sendSMS(attendanceLogDTO.longitude(), attendanceLogDTO.latitude(), getRfid(attendanceLogDTO.rfidCode()).getPhoneNumber());
//
////        webSocketService.broadcastBusLocation(BusLocationMessage
////                .builder()
////                .latitude(attendanceLogDTO.latitude())
////                .longitude(attendanceLogDTO.longitude())
////                .build());
//        return "Attendance logged successfully";
//    }
//
//    private String clockOut(AttendanceLogDTO attendanceLogDTO) {
//        LocalDateTime startOfDay = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0).withNano(0);
//        LocalDateTime endOfDay = LocalDateTime.now().withHour(23).withMinute(59).withSecond(59).withNano(999999999);
//
//        Optional<AttendanceLog> attendanceLogEntry = repository.findByRfidCodeEqualsAndTimeInBetweenAndTimeOutIsNull(
//                attendanceLogDTO.rfidCode(),
//                startOfDay,
//                endOfDay
//        );
//
//        if (attendanceLogEntry.isPresent()) {
//            attendanceLogEntry.get().setTimeOut(LocalDateTime.now());
//            attendanceLogEntry.get().setLatitude(attendanceLogDTO.latitude());
//            attendanceLogEntry.get().setLongitude(attendanceLogDTO.longitude());
//            repository.save(attendanceLogEntry.get());
//            smsService.sendSMS(attendanceLogDTO.longitude(), attendanceLogDTO.latitude(), getRfid(attendanceLogDTO.rfidCode()).getPhoneNumber());
//            return "Clocked Out Successfully";
//        }
//        return null;
//    }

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
                .map(this::getAttendanceLogResponse)
                .toList();
    }

    @Override
    public AttendanceLogResponse getAttendanceLog(Long id) {
        AttendanceLog attendanceLog = repository.findById(id).orElseThrow(
                () -> new RuntimeException("Attendance log not found with ID: " + id)
        );

        return getAttendanceLogResponse(attendanceLog);
    }

    private AttendanceLogResponse getAttendanceLogResponse(AttendanceLog attendanceLog) {
        Student student = getRfid(attendanceLog.getRfidCode());
        return AttendanceLogResponse.builder()
                .id(attendanceLog.getId())
                .rfidCode(attendanceLog.getRfidCode())
                .studentFirstName(student.getFirstName())
                .studentLastName(student.getLastName())
                .studentEmail(student.getEmail())
                .studentPhoneNumber(student.getPhoneNumber())
                .studentClass(student.getStudentClass())
                .timeIn(attendanceLog.getTimeIn())
                .timeOut(attendanceLog.getTimeOut())
                .latitude(attendanceLog.getLatitude())
                .longitude(attendanceLog.getLongitude())
                .build();
    }

    private Student getRfid(String rfidCode){
        return rfidService.getRfidByCode(rfidCode).getStudent();
    }
}
