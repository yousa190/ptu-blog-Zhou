package com.exm.blog.service;

import com.exm.blog.domain.ResponseResult;
import org.springframework.web.multipart.MultipartFile;

public interface UploadService {
 ResponseResult uploadImg(MultipartFile img);
 }