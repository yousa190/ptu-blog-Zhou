package com.exm.blog.service;

import com.exm.blog.domain.ResponseResult;
import com.exm.blog.domain.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 用户表 服务类
 * </p>
 *
 * @author zzm
 * @since 2025-05-23
 */
public interface IUserService extends IService<User> {

    ResponseResult userInfo();

    ResponseResult updateUserInfo(User user);

    ResponseResult register(User user);
}
