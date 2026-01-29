package com.appointmentservice.appointmentservice.VO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Patient {

    private Long id;
    private String fullName;
    private String birthDate;
    private String address;
    private String phone;
    private String email;

}
