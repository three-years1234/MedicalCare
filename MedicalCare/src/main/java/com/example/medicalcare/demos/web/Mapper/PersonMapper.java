package com.example.medicalcare.demos.web.Mapper;

import com.example.medicalcare.demos.web.Entity.Person;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface PersonMapper {
    @Insert("insert into person(name,password,tel,email,user_types) values(#{name},#{password},#{tel},#{email},#{userTypes})")
    @Options(useGeneratedKeys = true, keyProperty = "personId", keyColumn = "person_id")
    void register(Person person);
    @Select("select * from person where password=#{password}")
    Person query(String password);
}
