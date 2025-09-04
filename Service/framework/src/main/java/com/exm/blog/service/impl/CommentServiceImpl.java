package com.exm.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.exm.blog.Exception.SystemException;
import com.exm.blog.dao.UserMapper;
import com.exm.blog.domain.ResponseResult;
import com.exm.blog.domain.entity.Comment;
import com.exm.blog.domain.enums.AppHttpCodeEnum;
import com.exm.blog.dao.CommentMapper;
import com.exm.blog.domain.vo.CommentVo;
import com.exm.blog.domain.vo.PageVo;
import com.exm.blog.service.ICommentService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.exm.blog.utils.BeanCopyUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 评论表 服务实现类
 * </p>
 *
 * @author zzm
 * @since 2025-05-23
 */
@Service
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment> implements ICommentService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private CommentMapper commentMapper;

    @Override
    public ResponseResult commentList(String type, Long articleId, Integer pageNum, Integer pageSize) {
        LambdaQueryWrapper<Comment> queryWrapper = new LambdaQueryWrapper<Comment>()
                .eq(articleId!=null,Comment::getArticleId,articleId)
                .eq(Comment::getRootId,-1L)
                .eq(Comment::getType,type)
                .orderByDesc(Comment::getCreateTime);

        Page<Comment> page = new Page<>();

        Page<Comment> pages = commentMapper.selectPage(page, queryWrapper);

        List<CommentVo> res = toCommentVoList(pages.getRecords());

//        subCom
        res.forEach(commentVo ->{
            List<Comment> list = commentMapper
                    .selectList(new LambdaQueryWrapper<Comment>()
                            .eq(Comment::getRootId, commentVo.getId())
                            .orderByDesc(Comment::getCreateTime));
            commentVo.setChildren(BeanCopyUtils.copyBeanList(list,CommentVo.class));
        });



        return ResponseResult.okResult(new PageVo(res,page.getTotal()));
    }

    private List<CommentVo> toCommentVoList(List<Comment> list){
        List<CommentVo> list1 = BeanCopyUtils.copyBeanList(list, CommentVo.class);
        return list1.stream()
                .peek(commentVo-> commentVo.setUsername(userMapper.selectById(commentVo.getCreateBy())
                                .getUserName())
                        )
                .collect(Collectors.toList());
    }

    @Override
    public ResponseResult addComment(Comment comment) {

            //评论内容不能为空
            if (!StringUtils.hasText(comment.getContent())) {
                throw new SystemException(AppHttpCodeEnum.CONTENT_NOT_NULL);
            }
            save(comment);
            return ResponseResult.okResult();
    }
}
