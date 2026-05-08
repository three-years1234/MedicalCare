package com.example.medicalcare.demos.web.Service.ServiceImpl;

import com.example.medicalcare.demos.web.Entity.Person;
import com.example.medicalcare.demos.web.Mapper.PersonMapper;
import com.example.medicalcare.demos.web.Service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PersonServiceImpl implements PersonService {
    @Autowired
    private PersonMapper personMapper;
    @Override
    public void register(Person person) {
        personMapper.register(person);
    }

    @Override
    public Person query(String password) {
        Person p=personMapper.query(password);
        return p;
    }
}
