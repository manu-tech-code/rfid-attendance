package com.manuel.rfidattendance.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AttendanceLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String rfidCode;
    private LocalDateTime timeIn;
    private LocalDateTime timeOut;
    private LocalDateTime dateOfAttendance = LocalDateTime.now();
    private double longitude;
    private double latitude;
}
