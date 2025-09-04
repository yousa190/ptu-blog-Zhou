package com.exm.blog.service;

import com.exm.blog.domain.ResponseResult;
import com.exm.blog.domain.entity.User;

public interface IAdminLoginService {
 ResponseResult login(User user);
 }