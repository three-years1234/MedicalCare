package com.example.medicalcare.demos.web.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Person {
    private Integer personId;
    private String name;
    private String password;
    private String tel;
    private String email;
    private  int userTypes;
}
