package com.manuel.rfidattendance.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardResponse {
    int numberOfStudents;
    int numberOfStudentsAssignedRfid;
    int numberOfStudentsUnassignedRfid;
    int numberOfAttendanceRecords;
    int numberOfRfidTags;
    List<AttendanceLogResponse> attendanceLog;
}
