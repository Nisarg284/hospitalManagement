package com.n23.hospitalmanagement.repository;


import com.n23.hospitalmanagement.entity.Patient;
import com.n23.hospitalmanagement.entity.type.BloodGroupType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Long> {
    Patient findByName(String name);


    List<Patient> findPatientsByNameStartingWithAndBloodGroup(String name, BloodGroupType bloodGroup);


    @Query("select p.bloodGroup,count(p) from Patient p group by p.bloodGroup")
    List<Object[]> countEachBloodGroupType();


    @Query("select p from Patient" +
            " p LEFT JOIN fetch p.appointments" +
            " a LEFT join fetch a.doctor")
    List<Patient> findAllPatientsWithAppointment();

}
