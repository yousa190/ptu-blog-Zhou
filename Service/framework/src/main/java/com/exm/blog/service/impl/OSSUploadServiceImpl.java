package com.exm.blog.service.impl;

import com.exm.blog.Exception.SystemException;
import com.exm.blog.domain.ResponseResult;
import com.exm.blog.domain.enums.AppHttpCodeEnum;
import com.exm.blog.service.UploadService;
import com.exm.blog.utils.PathUtils;
import com.google.gson.Gson;
import com.qiniu.common.QiniuException;
import com.qiniu.http.Response;
import com.qiniu.storage.Configuration;
import com.qiniu.storage.Region;
import com.qiniu.storage.UploadManager;
import com.qiniu.storage.model.DefaultPutRet;
import com.qiniu.util.Auth;
import lombok.Data;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

@Service
@Data
@ConfigurationProperties(prefix = "oss")
 public class OSSUploadServiceImpl implements UploadService {


 private String accessKey;
 private String secretKey;
 private String bucket;
 private String domain;

 @Override
 public ResponseResult uploadImg(MultipartFile img) {
  String filename = img.getOriginalFilename();

//  判断后缀懒得做
  if (filename==null){
     throw new SystemException(AppHttpCodeEnum.FILE_TYPE_ERR);
  }
  if(img.getSize()>1024*1024) {
   throw new SystemException(AppHttpCodeEnum.FILE_TYPE_ERR);
  }
//生成文件名
    String pathname= PathUtils.generateFilePath(filename);

  String ur  =uploadOss(img,pathname);

  System.out.println(ur);


  return ResponseResult.okResult(ur);
 }


 private String uploadOss(MultipartFile img, String pathname) {
  //构造一个带指定 Region 对象的配置类
  Configuration cfg = new Configuration(Region.autoRegion());
  cfg.resumableUploadAPIVersion = Configuration.ResumableUploadAPIVersion.V2;// 指定分片上传版本
//...其他参数参考类注释
  UploadManager uploadManager = new UploadManager(cfg);
//...生成上传凭证，然后准备上传

//默认不指定key的情况下，以文件内容的hash值作为文件名
  try {
   String key = pathname;
   Auth auth = Auth.create(accessKey, secretKey);
   String upToken = auth.uploadToken(bucket);

   InputStream inputStream = img.getInputStream();
   try {
    Response response = uploadManager.put(inputStream, key, upToken,null,null);
    //解析上传成功的结果
    DefaultPutRet putRet = new Gson().fromJson(response.bodyString(), DefaultPutRet.class);

    return "http://sx453b33m.hn-bkt.clouddn.com/"+key;
   } catch (QiniuException ex) {
    ex.printStackTrace();
    if (ex.response != null) {
     System.err.println(ex.response);
     try {
      String body = ex.response.toString();
      System.err.println(body);
     } catch (Exception ignored) {
     }
    }
   }
  }catch (Exception e ){
   e.printStackTrace();
  }
  return null;
 }
}