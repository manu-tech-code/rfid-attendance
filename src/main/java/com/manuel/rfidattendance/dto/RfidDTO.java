package com.manuel.rfidattendance.dto;

import jakarta.validation.constraints.Min;

public record RfidDTO(
    @Min(value = 10, message = "RFID code must be at least 10 characters long")
    String code)
{
}
