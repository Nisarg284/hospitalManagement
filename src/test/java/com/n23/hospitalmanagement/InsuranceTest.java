package com.n23.hospitalmanagement;

import com.n23.hospitalmanagement.dto.CreateAppointmentRequestDto;
import com.n23.hospitalmanagement.entity.Appointment;
import com.n23.hospitalmanagement.entity.Insurance;
import com.n23.hospitalmanagement.entity.Patient;
import com.n23.hospitalmanagement.service.AppointmentService;
import com.n23.hospitalmanagement.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTest {

    @Autowired
    private InsuranceService insuranceService;

    @Autowired
    private AppointmentService appointmentService;

    @Test
    public void testInsurance(){
        Insurance insurance = Insurance.builder()
                .policyNumber("HDFC_2327")
                .provider("HDFC")
                .validUntil(LocalDate.of(2026,2,19))
                .build();




        Patient patient = insuranceService.assignInsuranceToPatient(insurance, 1L);
        insuranceService.assignInsuranceToPatient(insurance, 1L);
        insuranceService.assignInsuranceToPatient(insurance, 1L);


//        System.out.println(patient);

//        patient = insuranceService.disassociateInsuranceFromPatient(patient.getId());

//        System.out.println(patient);


    }

    @Test
    public void testAppointment(){

        Appointment appointment = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2025,11,8,12,0))
                .reason("heart Attack")
                .build();

        var newAppointment = appointmentService.createNewAppointment(new CreateAppointmentRequestDto());

        var a = 10;


        System.out.println(newAppointment);
    }

    @Test
    public void updateAppointment(){

        System.out.println(appointmentService.reAssignAppointmentToAnotherDoctor(1L,2L));

    }

    @Test
    public void bookAppointment(){
        Appointment a1 = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2025,11,9,8,0))
                .reason("Back Pain")
                .build();

        Appointment a2 = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2025,11,10,9,0))
                .reason("Head ach")
                .build();

        Appointment a3 = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2025,11,11,10,0))
                .reason("monthly check up")
                .build();

//        var newAppointment1 = appointmentService.createNewAppointment(a1,3L,7L);
//        var newAppointment2 = appointmentService.createNewAppointment(a2,3L,7L);
//        var newAppointment3 = appointmentService.createNewAppointment(a3,3L,7L);

    }





}
