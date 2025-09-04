package com.exm.blog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.exm.blog.domain.entity.Role;

import java.util.List;

/**
 * <p>
 * 角色信息表 服务类
 * </p>
 *
 * @author WH
 * @since 2025-06-18
 */
public interface IRoleService extends IService<Role> {

    List<String> selectRoleKeyByUserId(Long id);
}
