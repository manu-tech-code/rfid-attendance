package com.manuel.rfidattendance.response;

import lombok.*;

@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BusLocationMessage {
    private Double latitude;
    private Double longitude;
}
