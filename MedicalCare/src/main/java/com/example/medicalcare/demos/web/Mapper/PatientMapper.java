package com.example.medicalcare.demos.web.Mapper;

import com.example.medicalcare.demos.web.Entity.Patient;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface PatientMapper {
    @Select("select * from patient where id_card =#{idCard}")
    Patient queryById(String idCard);
    @Select("select * from patient where name=#{name}")
    Patient queryByName(String name);
    @Select("select * from patient")
    List<Patient> query();
    @Insert("insert into patient values(#{idCard},#{idType},#{name},#{socialSecurityNo},#{state})")
    void register(Patient patient);
}
