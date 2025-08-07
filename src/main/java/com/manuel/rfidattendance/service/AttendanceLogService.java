package com.manuel.rfidattendance.service;

import com.manuel.rfidattendance.dto.AttendanceLogDTO;
import com.manuel.rfidattendance.entity.AttendanceLog;
import com.manuel.rfidattendance.response.AttendanceLogResponse;

import java.util.List;

public interface AttendanceLogService {
    String addAttendanceLog(AttendanceLogDTO attendanceLogDTO);
    AttendanceLog updateAttendanceLog(AttendanceLogDTO attendanceLogDTO);
    List<AttendanceLogResponse> getAttendanceLogs();
    AttendanceLogResponse getAttendanceLog(Long id);
}
