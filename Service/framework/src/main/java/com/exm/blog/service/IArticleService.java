package com.exm.blog.service;

import com.exm.blog.domain.ResponseResult;
import com.exm.blog.domain.entity.Article;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 文章表 服务类
 * </p>
 *
 * @author zzm
 * @since 2025-05-23
 */
public interface IArticleService extends IService<Article> {
    ResponseResult hotArticleList();

    ResponseResult articleList(Integer pageNum, Integer pageSize, Long categoryId);

    ResponseResult getArticleDetail(java.lang.Long id);

    ResponseResult updateViewCount(Long id);
}
