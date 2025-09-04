package com.exm.blog.Controller;

import com.exm.blog.domain.ResponseResult;
import com.exm.blog.service.ILinkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * <p>
 * 友链 前端控制器
 * </p>
 *
 * @author zzm
 * @since 2025-05-23
 */
@Controller
@RequestMapping("/link")
public class LinkController {

    @Autowired
    ILinkService linkService;


    @GetMapping("/getAllLink")
    @ResponseBody
    public ResponseResult getAllLink(){
        return linkService.getAllLink();
    }

}
