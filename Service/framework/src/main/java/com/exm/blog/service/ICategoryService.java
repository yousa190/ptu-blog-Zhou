package com.exm.blog.service;

import com.exm.blog.domain.ResponseResult;
import com.exm.blog.domain.entity.Category;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 分类表 服务类
 * </p>
 *
 * @author zzm
 * @since 2025-05-23
 */
public interface ICategoryService extends IService<Category> {

    ResponseResult getCategoryList();
}
