package com.n23.hospitalmanagement.dto;

import com.n23.hospitalmanagement.entity.Doctor;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Value;

import java.io.Serializable;

/**
 * DTO for {@link Doctor}
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorResponseDto{
    private Long id;
    private String name;
    private String specialization;
    private String email;
}