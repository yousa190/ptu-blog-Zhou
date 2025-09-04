package com.exm.blog.filter;

import com.exm.blog.utils.RedisCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.util.StringUtils; // 用于 StringUtils.hasText()
import io.jsonwebtoken.Claims;               // JWT 解析的 Claims 对象
import com.exm.blog.utils.JwtUtil;            // 自定义的 JWT 工具类
import com.exm.blog.domain.ResponseResult;    // 自定义响应对象
import com.exm.blog.domain.enums.AppHttpCodeEnum; // 状态码枚举
import com.exm.blog.utils.WebUtils;           // 响应工具类
import com.alibaba.fastjson.JSON;             // FastJSON 序列化
import com.exm.blog.domain.entity.LoginUser;  // 登录用户对象
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken; // Security 认证对象
import org.springframework.security.core.context.SecurityContextHolder; // Security 上下文
import java.util.Objects;                     // Objects.isNull()
import javax.servlet.ServletException;        // Servlet 异常
import javax.servlet.FilterChain;             // Filter 链


@Component
 public class JwtAuthenticationTokenFilter extends OncePerRequestFilter {

 @Autowired
 private RedisCache redisCache;

 @Override
 protected void doFilterInternal(HttpServletRequest request,
                                 HttpServletResponse response, FilterChain filterChain) throws ServletException,
         IOException {
//获取请求头中的token
  String token = request.getHeader("token");
  if(!StringUtils.hasText(token)){
//说明该接口不需要登录  直接放行
   filterChain.doFilter(request, response);
   return;
  }
//解析获取userid
  Claims claims = null;
  try {
   claims = JwtUtil.parseJWT(token);
  }
  catch (Exception e) {
   e.printStackTrace();
//token超时  token非法
//响应告诉前端需要重新登录
   ResponseResult result =
           ResponseResult.errorResult(AppHttpCodeEnum.NEED_LOGIN);
   WebUtils.renderString(response, JSON.toJSONString(result));
   return;
  }
  String userId = claims.getSubject();
//从redis中获取用户信息
  LoginUser loginUser = redisCache.getCacheObject("bloglogin:" + userId);
//如果获取不到
  if(Objects.isNull(loginUser)){
//说明登录过期  提示重新登录
   ResponseResult result =
           ResponseResult.errorResult(AppHttpCodeEnum.NEED_LOGIN);
   WebUtils.renderString(response, JSON.toJSONString(result));
   return;
  }
//存入SecurityContextHolder
  UsernamePasswordAuthenticationToken authenticationToken = new
          UsernamePasswordAuthenticationToken(loginUser,null,null);
  SecurityContextHolder.getContext().setAuthentication(authenticationToken);
  filterChain.doFilter(request, response);
 }
}