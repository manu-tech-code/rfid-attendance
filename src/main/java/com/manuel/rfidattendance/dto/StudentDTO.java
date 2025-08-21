package com.manuel.rfidattendance.dto;


public record StudentDTO(
        String firstName,
        String lastName,
        String email,
        Long rfidId,
        String rfidCode) {
}
