package com.n23.hospitalmanagement.dto;

import lombok.Data;

import java.time.LocalDateTime;


@Data
public class CreateAppointmentRequestDto {


    private Long doctorId;
    private Long patientId;
    private String reason;
    private LocalDateTime appointmentTime;
}
