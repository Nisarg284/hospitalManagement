package com.n23.hospitalmanagement.service;

import com.n23.hospitalmanagement.dto.DoctorResponseDto;
import com.n23.hospitalmanagement.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {


    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;

    public List<DoctorResponseDto>getAllDoctors(){
        return doctorRepository.findAll()
                .stream().map((element) -> modelMapper.map(element, DoctorResponseDto.class))
                .toList();
    }
}
