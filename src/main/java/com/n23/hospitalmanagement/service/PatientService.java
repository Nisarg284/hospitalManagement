package com.n23.hospitalmanagement.service;


import com.n23.hospitalmanagement.dto.PatientResponseDto;
import com.n23.hospitalmanagement.entity.Patient;
import com.n23.hospitalmanagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public Patient getPatientById(Long id)
    {
        Patient p1 = patientRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Not found"));
        System.out.println(p1.toString());
        Patient p2 = patientRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Not found"));

//        p1.setName("Vrukshika");

        return p1;
    }

    @Transactional
    public void deletePatient(Long patientId)
    {
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        patientRepository.delete(patient);
    }

    @Transactional
    public List<PatientResponseDto> getAllPatients(Integer pageNumber,Integer pageSize){

        patientRepository.findAll()
                .forEach(System.out::println);


        return patientRepository.findAll(PageRequest.of(pageNumber, pageSize))
                .stream()
                .map((element) -> modelMapper.map(element, PatientResponseDto.class))
                .collect(Collectors.toList());

    }
}
