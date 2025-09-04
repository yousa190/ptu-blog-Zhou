package com.exm.blog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.exm.blog.domain.entity.Menu;

import java.util.List;


/**
 * <p>
 * 菜单权限表 服务类
 * </p>
 *
 * @author WH
 * @since 2025-06-18
 */
public interface IMenuService extends IService<Menu> {

    List<String> selectPermsByUserId(Long id);
}
