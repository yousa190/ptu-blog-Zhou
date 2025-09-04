package com.exm.blog.job;

import com.exm.blog.constant.SystemConstants;
import com.exm.blog.dao.ArticleMapper;
import com.exm.blog.domain.entity.Article;
import com.exm.blog.service.IArticleService;
import com.exm.blog.utils.RedisCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
 public class TestJob {

 @Autowired
 private RedisCache redisCache;
 @Autowired
 private IArticleService articleService;


// @Scheduled(cron = "0/5 * * * * ?")
 public void updCont(){
  Map<String, Object> cacheMap = redisCache.getCacheMap(SystemConstants.VIEW_CONT);
  List<Article> collect = cacheMap.entrySet().stream().map(ent ->
                  new Article(Long.valueOf(ent.getKey().toString()), Long.valueOf(ent.getValue().toString())))
          .collect(Collectors.toList());
  articleService.updateBatchById(collect);
 }
 }