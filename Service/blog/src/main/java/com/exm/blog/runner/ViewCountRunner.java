package com.exm.blog.runner;

import com.exm.blog.constant.SystemConstants;
import com.exm.blog.dao.ArticleMapper;
import com.exm.blog.domain.entity.Article;
import com.exm.blog.utils.RedisCache;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ViewCountRunner implements CommandLineRunner {
 @Resource
 private ArticleMapper articleMapper;

 @Resource
 private RedisCache  redisCache;


 @Override
 public void run(String... args) throws Exception {
  List<Article> list = articleMapper.selectList(null);
  HashMap<String, Object> map = new HashMap<>();

  list.stream().map(article ->
                  map.put(article.getId().toString(),article.getViewCount().intValue()))
          .collect(Collectors.toList());

  redisCache.setCacheMap(SystemConstants.VIEW_CONT,map);

 }
}
