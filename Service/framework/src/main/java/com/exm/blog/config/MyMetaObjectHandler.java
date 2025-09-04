package com.exm.blog.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.exm.blog.utils.SecurityUtils;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Date;

@Component
 public class MyMetaObjectHandler implements MetaObjectHandler {
  
 @Override
  public  void insertFill(MetaObject metaObject ) {

   Long id =null;
  try {
   id=SecurityUtils.getUserId();
  }catch (Exception e){
    e.printStackTrace();
    id= -1L;
  }
  this.setFieldValByName("createTime", LocalDateTime.now(),metaObject);
   this.setFieldValByName("updateTime", LocalDateTime.now(),metaObject);
   this.setFieldValByName("createBy", id,metaObject);
   this.setFieldValByName("updateBy", id,metaObject);

 }
      

  @Override
  public void updateFill(MetaObject metaObject) {

   Long id =null;
   try {
    id=SecurityUtils.getUserId();
   }catch (Exception e){
    e.printStackTrace();
    id= -1L;
   }
   this.setFieldValByName("updateTime", LocalDateTime.now(),metaObject);
   this.setFieldValByName("updateBy", id,metaObject);

  }
}

