package com.exm.blog.service;

import com.exm.blog.domain.ResponseResult;
import com.exm.blog.domain.entity.Comment;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 评论表 服务类
 * </p>
 *
 * @author zzm
 * @since 2025-05-23
 */
public interface ICommentService extends IService<Comment> {

    ResponseResult commentList(String articleComment, Long articleId, Integer pageNum, Integer pageSize);

    ResponseResult addComment(Comment comment);
}
