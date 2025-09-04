package com.exm.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.exm.blog.constant.SystemConstants;
import com.exm.blog.dao.CategoryMapper;
import com.exm.blog.domain.ResponseResult;
import com.exm.blog.domain.entity.Article;
import com.exm.blog.dao.ArticleMapper;
import com.exm.blog.domain.entity.Category;
import com.exm.blog.domain.vo.ArticleDetailVo;
import com.exm.blog.domain.vo.ArticleListVo;
import com.exm.blog.domain.vo.HotArticleVo;
import com.exm.blog.domain.vo.PageVo;
import com.exm.blog.service.IArticleService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.exm.blog.utils.RedisCache;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 文章表 服务实现类
 * </p>
 *
 * @author zzm
 * @since 2025-05-23
 */
@Service
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper, Article>
        implements IArticleService {
    @Autowired
    private ArticleMapper articleMapper;


    @Autowired
    private CategoryMapper categoryMapper;

    @Autowired
    private RedisCache redisCache;

    @Override
    public ResponseResult hotArticleList() {
        //查询热门文章 封装成ResponseResult返回
        LambdaQueryWrapper<Article> queryWrapper = new LambdaQueryWrapper<>();

        //必须是正式文章
        queryWrapper.eq(Article::getStatus, SystemConstants.ARTICLE_STATUS_NORMAL);
        //按照浏览量进行排序
        queryWrapper.orderByDesc(Article::getViewCount);
        //最多只查询10条
        Page<Article> page = new Page(1, 10);
        articleMapper.selectPage(page, queryWrapper);
        List<Article> articles = page.getRecords();

        //bean拷贝
        List<HotArticleVo> articleVos = new ArrayList<>();
        for (Article article : articles) {
            HotArticleVo vo = new HotArticleVo();
            BeanUtils.copyProperties(article, vo);
            articleVos.add(vo);
        }
        return ResponseResult.okResult(articleVos);

    }

    @Override
    public ResponseResult articleList(Integer pageNum, Integer pageSize, Long categoryId) {
        LambdaQueryWrapper<Article> query = new LambdaQueryWrapper<>();
        query.eq(Article::getStatus,SystemConstants.ARTICLE_STATUS_NORMAL).orderByDesc(Article::getIsTop)
                .eq(categoryId!=0,Article::getCategoryId,categoryId);
        Page<Article> page = new Page<>(pageNum, pageSize);
        Page<Article> articlePages = articleMapper.selectPage(page, query);

        ArrayList<ArticleListVo> articleListVos = new ArrayList<>();

        for (Article ar : articlePages.getRecords()) {
            ArticleListVo articleListVo = new ArticleListVo();
            BeanUtils.copyProperties(ar,articleListVo);

//            获取分类名
            Category category = categoryMapper.selectById(ar.getCategoryId());
            articleListVo.setCategoryName(category.getName());
            articleListVos.add(articleListVo);
        }

        return ResponseResult.okResult( new PageVo(articleListVos,articlePages.getTotal()));
    }

    @Override
    public ResponseResult getArticleDetail(Long id) {
        Article article = articleMapper.selectById(id);
        ArticleDetailVo vo = new ArticleDetailVo();
        BeanUtils.copyProperties(article,vo);
        Category category = categoryMapper.selectById(article.getCategoryId());
        vo.setCategoryName(category.getName());
        return ResponseResult.okResult(vo);
    }

    @Override
    public ResponseResult updateViewCount(Long id) {
        redisCache.addCacheMapValue(SystemConstants.VIEW_CONT,id.toString(),1);
        return null;
    }
}
