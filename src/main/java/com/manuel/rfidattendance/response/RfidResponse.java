package com.manuel.rfidattendance.response;

import lombok.*;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RfidResponse {
    private Long id;
    private String code;
    private String studentName;
}
