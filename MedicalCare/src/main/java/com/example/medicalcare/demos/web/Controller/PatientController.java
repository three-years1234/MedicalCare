package com.example.medicalcare.demos.web.Controller;

import com.example.medicalcare.demos.web.Entity.Patient;
import com.example.medicalcare.demos.web.Entity.Result;
import com.example.medicalcare.demos.web.Service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.constraints.Pattern;

@RestController
@RequestMapping("/patient")
public class PatientController {
    @Autowired
    private PatientService patientService;

    @PostMapping("/register")
    public Result register(HttpServletRequest request,@RequestBody Patient patient){
        if(request.getSession().getAttribute("personId")==null) return Result.error("未登录");
        return patientService.register(patient);
    }

    @PostMapping("/query")
    public Result query(HttpServletRequest request,
                        @RequestParam(required = false) String idCard,
                        @RequestParam(required = false) String name){
        if(request.getSession().getAttribute("personId")==null) return Result.error("未登录");
        if(idCard!=null&&name==null) return patientService.queryById(idCard);
        if(idCard==null&&name!=null) return patientService.queryByName(name);
        return Result.success(patientService.query());
    }

}
