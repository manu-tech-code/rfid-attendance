package com.manuel.rfidattendance.dto;


public record StudentDTO(
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        Long rfidId,
        String rfidCode,
        String studentClass,
        String parentName) {
}
