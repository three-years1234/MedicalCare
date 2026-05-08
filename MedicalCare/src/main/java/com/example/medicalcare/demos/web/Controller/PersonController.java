package com.example.medicalcare.demos.web.Controller;

import com.example.medicalcare.demos.web.Entity.Person;
import com.example.medicalcare.demos.web.Entity.Result;
import com.example.medicalcare.demos.web.Service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/person")
public class PersonController {
    @Autowired
    private PersonService personService;

    @PostMapping("register")
    public Result register(HttpServletRequest request,@RequestBody Person person){
        if(request.getSession().getAttribute("personId")==null) return Result.error("未登录");
        if(personService.query(person.getPassword())!=null) return Result.error("该账号已存在");
        personService.register(person);
        return Result.success("注册成功",person.getPersonId());
    }

    @PostMapping("/login")
    public Result login(HttpServletRequest request, @RequestBody Person person){
        Person p=personService.query(person.getPassword());
        if(p==null) return Result.error("账号异常");
        if(!p.getName().equals(person.getName())) return Result.error("用户名错误");
        if(p.getUserTypes()!= person.getUserTypes()) return Result.error("登录失败，用户身份错误");
        request.getSession().setAttribute("personId",p.getPersonId());
        return Result.success(p);
    }
}
