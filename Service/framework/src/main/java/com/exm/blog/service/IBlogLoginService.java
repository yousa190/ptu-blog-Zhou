package com.exm.blog.service;

import com.exm.blog.domain.ResponseResult;
import com.exm.blog.domain.entity.User;
import org.springframework.stereotype.Service;

@Service
public interface IBlogLoginService {
    ResponseResult login(User user);

    ResponseResult logout();
}