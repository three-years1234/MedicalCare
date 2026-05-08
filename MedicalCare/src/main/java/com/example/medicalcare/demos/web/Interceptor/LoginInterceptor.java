package com.example.medicalcare.demos.web.Interceptor;

import com.example.medicalcare.demos.web.Entity.Result;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class LoginInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle (HttpServletRequest request, HttpServletResponse response,Object handler) throws Exception {
        if(request.getSession().getAttribute("personId")==null){
            response.setContentType("application/json;charset=utf-8");
            response.getWriter().write(new ObjectMapper().writeValueAsString(Result.error("请先登录")));
            return false;
        }
        return true;
    }
}
