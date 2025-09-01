package com.manuel.rfidattendance.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String rfidCode;
    private Long rfidId;
    private String studentClass;
    private String parentName;
    private Boolean deleted;

}
