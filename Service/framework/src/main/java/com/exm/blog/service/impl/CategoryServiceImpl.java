package com.exm.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.exm.blog.constant.SystemConstants;
import com.exm.blog.dao.ArticleMapper;
import com.exm.blog.domain.ResponseResult;
import com.exm.blog.domain.entity.Article;
import com.exm.blog.domain.entity.Category;
import com.exm.blog.dao.CategoryMapper;
import com.exm.blog.domain.vo.CategoryVo;
import com.exm.blog.service.ICategoryService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * <p>
 * 分类表 服务实现类
 * </p>
 *
 * @author zzm
 * @since 2025-05-23
 */
@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category> implements ICategoryService {

    @Autowired
    private ArticleMapper articleMapper;

    @Autowired
    private  CategoryMapper categoryMapper;

    @Override
    public ResponseResult getCategoryList() {
        LambdaQueryWrapper<Article> query = new LambdaQueryWrapper<>();
        //正式发布
        query.eq(Article::getStatus, SystemConstants.ARTICLE_STATUS_NORMAL);

        List<Article> articles = articleMapper.selectList(query);

//      获取id
        Set<Long> set = articles.stream().map(Article::getCategoryId).collect(Collectors.toSet());

        List<Category> categories = categoryMapper.selectBatchIds(set);

        ArrayList<CategoryVo> categoryVos = new ArrayList<>();

        for (Category category : categories) {
            CategoryVo vo = new CategoryVo();
            BeanUtils.copyProperties(category,vo);
            categoryVos.add(vo);
        }

        return ResponseResult.okResult(categoryVos);
    }
}
