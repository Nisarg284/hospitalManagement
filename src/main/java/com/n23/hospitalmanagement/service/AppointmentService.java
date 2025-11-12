package com.n23.hospitalmanagement.service;


import com.n23.hospitalmanagement.dto.AppointmentResponseDto;
import com.n23.hospitalmanagement.dto.CreateAppointmentRequestDto;
import com.n23.hospitalmanagement.entity.Appointment;
import com.n23.hospitalmanagement.entity.Doctor;
import com.n23.hospitalmanagement.entity.Patient;
import com.n23.hospitalmanagement.repository.AppointmentRepository;
import com.n23.hospitalmanagement.repository.DoctorRepository;
import com.n23.hospitalmanagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final ModelMapper modelMapper;


    @Transactional
    public AppointmentResponseDto createNewAppointment(CreateAppointmentRequestDto createAppointmentRequestDto)
    {
        Long doctorId = createAppointmentRequestDto.getDoctorId();
        Long patientId = createAppointmentRequestDto.getPatientId();


        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new EntityNotFoundException("Doctor is not Exists with this id: "+doctorId));

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Patient is not Exists with id: "+patientId));

        Appointment appointment = Appointment.builder()
                .reason(createAppointmentRequestDto.getReason())
                .appointmentTime(createAppointmentRequestDto.getAppointmentTime())
                .build();

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        patient.getAppointments().add(appointment);
        doctor.getAppointments().add(appointment);

        appointment = appointmentRepository.save(appointment);

        return modelMapper.map(appointment, AppointmentResponseDto.class);
    }


    @Transactional
    public Appointment reAssignAppointmentToAnotherDoctor(Long appointmentId, Long doctorId)
    {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new EntityNotFoundException("Appointment not found"));

        Doctor newDoctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new EntityNotFoundException("Doctor not found with this Id: "+doctorId));

        appointment.setDoctor(newDoctor);
        newDoctor.getAppointments().add(appointment);

        return appointment;
    }

    @Transactional
    public List<AppointmentResponseDto> allAppointmentsOfThisDoctor(Long doctorId)
    {

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(()->new EntityNotFoundException("doctor not found with id:"+doctorId));

        return doctor.getAppointments().stream().map((element) -> modelMapper.map(element, AppointmentResponseDto.class))
                .collect((Collectors.toList()));

    }
}
