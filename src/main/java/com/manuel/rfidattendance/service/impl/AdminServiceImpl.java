package com.manuel.rfidattendance.service.impl;

import com.manuel.rfidattendance.response.DashboardResponse;
import com.manuel.rfidattendance.service.AdminService;
import com.manuel.rfidattendance.service.AttendanceLogService;
import com.manuel.rfidattendance.service.RfidService;
import com.manuel.rfidattendance.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {
    private final StudentService studentService;
    private final RfidService rfidService;
    private final AttendanceLogService attendanceLogService;

    @Override
    public DashboardResponse getDashboardMetrics() {
        return DashboardResponse.builder()
                .numberOfStudents(studentService.getStudents().size())
                .numberOfStudentsUnassignedRfid(studentService.getUnassignedRfidStudents().size())
                .numberOfStudentsAssignedRfid(studentService.getAssignedRfidStudents().size())
                .numberOfRfidTags(rfidService.getRfidList().size())
                .numberOfAttendanceRecords(attendanceLogService.getAttendanceLogs().size())
                .attendanceLog(attendanceLogService.getAttendanceLogs())
                .build();
    }
}
