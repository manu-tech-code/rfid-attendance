package com.manuel.rfidattendance.controller;

import com.manuel.rfidattendance.dto.AttendanceLogDTO;
import com.manuel.rfidattendance.response.AttendanceLogResponse;
import com.manuel.rfidattendance.service.AttendanceLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AttendanceLogController {
    private final AttendanceLogService attendanceLogService;

    @GetMapping()
    public ResponseEntity<List<AttendanceLogResponse>> getAttendanceLogs(){
        return ResponseEntity.ok(attendanceLogService.getAttendanceLogs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AttendanceLogResponse> getAttendanceLog(@PathVariable Long id){
        return ResponseEntity.ok(attendanceLogService.getAttendanceLog(id));
    }

    @PostMapping("/add")
    public ResponseEntity<String> addAttendanceLog(@RequestBody AttendanceLogDTO attendanceLogDTO){
        return ResponseEntity.ok(attendanceLogService.addAttendanceLog(attendanceLogDTO));
    }
}
