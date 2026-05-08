package com.example.medicalcare.demos.web.Service.ServiceImpl;

import com.example.medicalcare.demos.web.Entity.Patient;
import com.example.medicalcare.demos.web.Entity.Result;
import com.example.medicalcare.demos.web.Mapper.PatientMapper;
import com.example.medicalcare.demos.web.Service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {
    @Autowired
    private PatientMapper patientMapper;

    @Override
    public Result register(Patient patient) {
        if(patientMapper.queryById(patient.getIdCard())!=null) return Result.error("失败，账号已存在");
        patientMapper.register(patient);
        return Result.success();
    }

    @Override
    public Result queryById(String idCard) {
        if(patientMapper.queryById(idCard)==null) return Result.error("查询失败");
           return Result.success(patientMapper.queryById(idCard));
    }

    @Override
    public Result queryByName(String name) {
        if(patientMapper.queryByName(name)==null) return Result.error("查询失败");
        return Result.success(patientMapper.queryByName(name));
    }

    @Override
    public List<Patient> query() {
        return patientMapper.query();
    }
}
