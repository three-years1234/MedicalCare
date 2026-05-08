package com.example.medicalcare.demos.web.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Patient {
    private String idCard;
    private int idType;
    private String name;
    private String socialSecurityNo;
    private int state;
}
