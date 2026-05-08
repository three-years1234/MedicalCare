package com.example.medicalcare.demos.web.Service;

import com.example.medicalcare.demos.web.Entity.Person;

public interface PersonService {
    void register(Person person);

    Person query(String password);
}
