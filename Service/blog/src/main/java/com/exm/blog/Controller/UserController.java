package com.exm.blog.Controller;

import com.exm.blog.annotation.SystemLog;
import com.exm.blog.domain.ResponseResult;
import com.exm.blog.domain.entity.User;
import com.exm.blog.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;

/**
 * <p>
 * 用户表 前端控制器
 * </p>
 *
 * @author zzm
 * @since 2025-05-23
 */
@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private IUserService userService;


    @GetMapping("/userInfo")
    @ResponseBody
    public ResponseResult userInfo() {
        return userService.userInfo();
    }

    @PutMapping("/userInfo")
    @ResponseBody
    @SystemLog(businessName = "更新用户信息接口")
    public ResponseResult updateUserInfo(@RequestBody User user){
        return userService.updateUserInfo(user);
    }

    @PostMapping("/register")
    public ResponseResult register(@RequestBody User user){
        return userService.register(user);
    }


}
