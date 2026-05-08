package com.example.medicalcare.demos.web.ExceptionHandler;

import antlr.StringUtils;
import com.example.medicalcare.demos.web.Entity.Result;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler{
    @ExceptionHandler(Exception.class)
    public Result<String> handleException (Exception ex){
        if(ex.getMessage().contains("NullPointerException")) return Result.error("空指针异常");
        if(ex.getMessage().contains("DuplicateKey")) return Result.error("数据重复");
        if(ex.getMessage().contains("Timeout")) return Result.error("请求超时，请稍后重试");
        if(ex.getMessage().contains("MySQL")||ex.getMessage().contains("mysql")) return Result.error("数据库异常");
        return Result.error("系统异常");
    }
}
