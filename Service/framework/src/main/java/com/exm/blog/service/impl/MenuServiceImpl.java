package com.exm.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.exm.blog.constant.SystemConstants;
import com.exm.blog.dao.MenuMapper;
import com.exm.blog.domain.entity.Menu;
import com.exm.blog.service.IMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import static javax.management.Query.eq;

/**
 * <p>
 * 菜单权限表 服务实现类
 * </p>
 *
 * @author WH
 * @since 2025-06-18
 */
@Service
public class MenuServiceImpl extends ServiceImpl<MenuMapper, Menu> implements IMenuService {

    @Autowired
    MenuMapper menuMapper;

    @Override
    public List<String> selectPermsByUserId(Long id) {
        //如果是管理员，返回所有的权限标识
        if(id==1L) {
            LambdaQueryWrapper<Menu> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.in(Menu::getMenuType, "C", "F")
                    .eq(Menu::getStatus, SystemConstants.STATUS_NORMAl);
            List<Menu> menus = menuMapper.selectList(queryWrapper);
            return menus.stream().map(Menu::getPerms).collect(Collectors.toList());
        }
//否则返回用户所具有的
        List<String> res =  menuMapper.selectPermsByUserId(id);
       return res;
    }
}
