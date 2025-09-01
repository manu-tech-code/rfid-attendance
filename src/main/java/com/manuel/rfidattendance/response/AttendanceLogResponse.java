package com.manuel.rfidattendance.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AttendanceLogResponse {
    private Long id;
    private String rfidCode;
    private String studentFirstName;
    private String studentLastName;
    private String studentEmail;
    private String studentPhoneNumber;
    private String studentClass;
    private LocalDateTime timeIn;
    private LocalDateTime timeOut;
    private double latitude;
    private double longitude;

}
