package com.n23.hospitalmanagement.service;


import com.n23.hospitalmanagement.entity.Insurance;
import com.n23.hospitalmanagement.entity.Patient;
import com.n23.hospitalmanagement.repository.InsuranceRepository;
import com.n23.hospitalmanagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;


    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance,Long patientId)
    {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Patient Not Found with Id: "+patientId));

        patient.setInsurance(insurance);
        insurance.setPatient(patient); // bidirectional Consistency will be maintained by this

        return patient;
    }


    @Transactional
    public Patient disassociateInsuranceFromPatient(Long patientId)
    {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Patient Not Found with Id: "+patientId));

        patient.setInsurance(null);

        return patient;

    }
}
