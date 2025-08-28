package com.management.hospitalManagement;

import com.management.hospitalManagement.entity.Patient;
import com.management.hospitalManagement.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientTest {

    @Autowired
    private PatientRepository patientRepository;


    @Test
    public void getAllStudent(){
        List<Patient> patientList=patientRepository.findAll();
        System.out.println(patientList);
    }
}
