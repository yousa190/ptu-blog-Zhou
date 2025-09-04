package com.exm.blog.service;

import com.exm.blog.domain.ResponseResult;
import com.exm.blog.domain.entity.Link;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 友链 服务类
 * </p>
 *
 * @author zzm
 * @since 2025-05-23
 */
public interface ILinkService extends IService<Link> {

    ResponseResult getAllLink();
}
