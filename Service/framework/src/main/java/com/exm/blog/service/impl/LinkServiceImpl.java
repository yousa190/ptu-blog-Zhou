package com.exm.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.exm.blog.constant.SystemConstants;
import com.exm.blog.domain.ResponseResult;
import com.exm.blog.domain.entity.Link;
import com.exm.blog.dao.LinkMapper;
import com.exm.blog.domain.vo.LinkVo;
import com.exm.blog.service.ILinkService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 友链 服务实现类
 * </p>
 *
 * @author zzm
 * @since 2025-05-23
 *
 */
@Service
public class LinkServiceImpl extends ServiceImpl<LinkMapper, Link> implements ILinkService {


    @Autowired
    private LinkMapper linkMapper;

    @Override
    public ResponseResult getAllLink() {
        LambdaQueryWrapper<Link> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Link::getStatus, SystemConstants.ARTICLE_STATUS_NORMAL);

        List<Link> links = linkMapper.selectList(wrapper);

        ArrayList<LinkVo> linkVos = new ArrayList<>();
        for (Link link : links ) {
            LinkVo vo = new LinkVo();

            BeanUtils.copyProperties(link,vo);
            linkVos.add(vo);
        }
        return ResponseResult.okResult(linkVos);
    }
}
