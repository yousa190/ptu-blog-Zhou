package com.exm.blog.Controller;

import com.alibaba.excel.util.StringUtils;
import com.exm.blog.domain.ResponseResult;
import com.exm.blog.domain.entity.User;
import com.exm.blog.domain.enums.AppHttpCodeEnum;
import com.exm.blog.Exception.SystemException;
import com.exm.blog.service.IBlogLoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
 public class BlogLoginController {

    @Qualifier("blogLoginServiceImpl")
    @Autowired
    private IBlogLoginService blogLoginService;

    @PostMapping("/login")
    public ResponseResult login(@RequestBody User user){


        return blogLoginService.login(user);
    }

    @PostMapping("/logout")
    public ResponseResult logout(){
        return blogLoginService.logout();
    }
}