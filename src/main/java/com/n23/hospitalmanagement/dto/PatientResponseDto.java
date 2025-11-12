package com.n23.hospitalmanagement.dto;

import com.n23.hospitalmanagement.entity.Patient;
import com.n23.hospitalmanagement.entity.type.BloodGroupType;
import lombok.Data;
import lombok.Value;

import java.time.LocalDate;

/**
 * DTO for {@link Patient}
 */
@Data
public class PatientResponseDto {
    private Long id;
    private String name;
    private LocalDate birthDate;
    private String gender;
    private BloodGroupType bloodGroup;
}