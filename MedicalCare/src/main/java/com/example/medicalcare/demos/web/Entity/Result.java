package com.example.medicalcare.demos.web.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result<T> {
    private  int code;
    private  String msg;
    private T data;
    public static <T> Result<T> success(T data){
        Result<T> r=new Result<>();
        r.code=1;
        r.msg="操作成功";
        r.data=data;
        return r;
    }

    public static <T> Result<T> success(String msg,T data){
        Result<T> r=new Result<>();
        r.code=1;
        r.msg=msg;
        r.data=data;
        return r;
    }

    public static Result<String> error(String msg){
        Result r=new Result();
        r.code=0;
        r.msg=msg;
        r.data=null;
        return r;
    }

}
