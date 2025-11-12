package com.n23.hospitalmanagement;


import com.n23.hospitalmanagement.entity.Patient;
import com.n23.hospitalmanagement.repository.PatientRepository;
import com.n23.hospitalmanagement.service.PatientService;
import com.n23.hospitalmanagement.entity.type.BloodGroupType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.List;

@SpringBootTest
public class PatientTests {

    @Autowired
    private PatientService patientService;

    @Autowired
    PatientRepository patientRepository;


    @Test
    public void findAllAppointments(){
        List<Patient> patientList = patientRepository.findAllPatientsWithAppointment();

        for(Patient pt : patientList)
        {
            System.out.println(pt);
        }

    }


    @Test
    public void deletePatient(){

        patientService.deletePatient(2L);

    }

    @Test
    public void testTransectionMethods(){
//        Patient patient = patientService.getPatientById(1L);

        Patient patient = patientRepository.findByName("Isha Desai");

        List<Patient> p2 = patientRepository.findPatientsByNameStartingWithAndBloodGroup("R",BloodGroupType.B_POSITIVE);
//        List<Patient> allSameBirthDate = patientRepository.

//        List<Object[]> countEachBloodGroupType(@Param("bloodGroup") BloodGroupType bloodGroup);

        List<Object[]> allBloodGroupCounts = patientRepository.countEachBloodGroupType();

        Page<Patient>patientPage = patientRepository.findAll(PageRequest.of(1,3));

//        System.out.println();

        for(Patient pt : patientPage)
        {
            System.out.println(pt);
        }



//        System.out.println(allBloodGroupCounts);
//
//        for (Object[] ob : allBloodGroupCounts)
//        {
//            System.out.println(ob[0]+" , "+ob[1]);
//        }
//
//        System.out.println(patient);
//        System.out.println(p2);
     }
}
