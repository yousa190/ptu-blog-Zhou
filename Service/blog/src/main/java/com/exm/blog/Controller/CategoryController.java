package com.exm.blog.Controller;

import com.exm.blog.domain.ResponseResult;
import com.exm.blog.service.ICategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * <p>
 * 分类表 前端控制器
 * </p>
 *
 * @author zzm
 * @since 2025-05-23
 */
@Controller
@RequestMapping("/category")
public class CategoryController {
    @Autowired
    private ICategoryService categoryService;
    @GetMapping("/getCategoryList")
    @ResponseBody
    public ResponseResult getCategoryList() {
        return categoryService.getCategoryList();
    }
}
