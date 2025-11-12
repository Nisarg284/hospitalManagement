package com.n23.hospitalmanagement.dto;

import lombok.Data;


import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * DTO for {@link com.n23.hospitalmanagement.entity.Appointment}
 */
@Data
public class AppointmentResponseDto{
    private Long id;
    private LocalDateTime appointmentTime;
    private String reason;
    private DoctorResponseDto doctorResponseDto;
}