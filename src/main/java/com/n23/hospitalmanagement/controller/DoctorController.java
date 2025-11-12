package com.n23.hospitalmanagement.controller;


import com.n23.hospitalmanagement.dto.AppointmentResponseDto;
import com.n23.hospitalmanagement.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/doctors")
@RequiredArgsConstructor
public class DoctorController {


    private final AppointmentService appointmentService;

    @GetMapping("/appointments")
    public ResponseEntity<List<AppointmentResponseDto>> getAllAppointments(){

        return ResponseEntity.ok(appointmentService.allAppointmentsOfThisDoctor(1L));
    }
}
