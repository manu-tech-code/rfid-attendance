package com.manuel.rfidattendance.dto;

import java.time.LocalDateTime;

public record AttendanceLogDTO(
        String rfidCode,
        LocalDateTime timeIn,
        LocalDateTime timeOut
) {
}
