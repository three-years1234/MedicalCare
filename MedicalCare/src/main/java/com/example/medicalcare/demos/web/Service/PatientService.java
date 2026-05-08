package com.example.medicalcare.demos.web.Service;

import com.example.medicalcare.demos.web.Entity.Patient;
import com.example.medicalcare.demos.web.Entity.Result;

import java.util.List;


public interface PatientService {
    Result register(Patient patient) ;

    Result queryById(String idCard);

    Result queryByName(String name);

    List<Patient> query();
}
