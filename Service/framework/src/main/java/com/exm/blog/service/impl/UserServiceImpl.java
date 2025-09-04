package com.exm.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.exm.blog.Exception.SystemException;
import com.exm.blog.domain.ResponseResult;
import com.exm.blog.domain.entity.User;
import com.exm.blog.dao.UserMapper;
import com.exm.blog.domain.enums.AppHttpCodeEnum;
import com.exm.blog.domain.vo.UserInfoVo;
import com.exm.blog.service.IUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.exm.blog.utils.BeanCopyUtils;
import com.exm.blog.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 * 用户表 服务实现类
 * </p>
 *
 * @author zzm
 * @since 2025-05-23
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {

    @Autowired
    private UserMapper userMapper;

    @Resource
    private PasswordEncoder passwordEncoder;

    @Override
    public ResponseResult userInfo() {

        Long id = SecurityUtils.getUserId();
        User user = userMapper.selectById(id);

        return ResponseResult.okResult(BeanCopyUtils.copyBean(user, UserInfoVo.class));
    }


    @Override
    public ResponseResult updateUserInfo(User user) {
        updateById(user);
        return ResponseResult.okResult();
    }

    @Override
    public ResponseResult register(User user) {
        if (user.getUserName().isEmpty()){
            throw new SystemException(AppHttpCodeEnum.USERNAME_NOT_NULL);
        }

        if (user.getEmail().isEmpty()){
            throw new SystemException(AppHttpCodeEnum.EMAIL_NOT_NULL);
        }


        if (userNameExist(user.getUserName())){
            throw new SystemException(AppHttpCodeEnum.USERNAME_EXIST);
        }

        if (emailExist(user.getEmail())){
            throw new SystemException(AppHttpCodeEnum.EMAIL_EXIST);
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userMapper.insert(user);

        return ResponseResult.okResult();
    }

    private boolean emailExist(String email) {
        return userMapper.selectCount(new LambdaQueryWrapper<User>().eq(User::getEmail,email))>0;
    }
    private boolean userNameExist(String userName) {
        return userMapper.selectCount(new LambdaQueryWrapper<User>().eq(User::getUserName,userName))>0;
    }


}
