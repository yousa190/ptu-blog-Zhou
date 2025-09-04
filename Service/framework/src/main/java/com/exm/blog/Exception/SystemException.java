package com.exm.blog.Exception;

import com.exm.blog.domain.enums.AppHttpCodeEnum;
import lombok.Getter;
import lombok.Setter;


public class SystemException extends RuntimeException{
    private int code;
    @Setter
    private String msg;
    public int getCode() {
        return code;
    }
    public String getMsg() {
        return msg;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public SystemException(AppHttpCodeEnum httpCodeEnum) {
        super(httpCodeEnum.getMsg());
        this.code = httpCodeEnum.getCode();
        this.msg = httpCodeEnum.getMsg();
    }
}
