package com.exm.blog.annotation.aspect;

import com.alibaba.fastjson.JSON;
import com.exm.blog.annotation.SystemLog;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.Request;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;

@Component
 @Aspect
 @Slf4j
 public class LogAspect {


 @Pointcut("@annotation(com.exm.blog.annotation.SystemLog)")
 public void pointcut(){


 }

@Around("pointcut()")
  public Object print(ProceedingJoinPoint joinPoint) throws Throwable {
 try {

  // 处理前置日志
  HandleBe(joinPoint);
  Object proceed = joinPoint.proceed();
  // 处理后置日志
  HandleAf(proceed);

  return proceed;
 }catch (Throwable e){
  log.error("Error in method execution: ", e);
   throw new RuntimeException(e);

 }finally {
   log.info("=======End=======" + System.lineSeparator());
 }
}



private void HandleBe(ProceedingJoinPoint joinPoint){
 ServletRequestAttributes requestAttributes = (ServletRequestAttributes)RequestContextHolder.getRequestAttributes();
 HttpServletRequest request = requestAttributes.getRequest();
// 签名接口
 MethodSignature signature = (MethodSignature)joinPoint.getSignature();

 log.info("=======Start=======");
 // 打印请求 URL
 log.info("URL: {}",request.getRequestURL().toString());
 // 打印描述信息
 log.info("BusinessName   : {}",signature.getMethod().getAnnotation(SystemLog.class).businessName());
// 打印 Http method
 log.info("HTTP Method     : {}", request.getMethod() );
 // 打印调用 controller 的全路径以及执行方法
 log.info("Class Method   : {}.{}",signature.getDeclaringTypeName(),signature.getName());
 // 打印请求的 IP
 log.info("IP: {}",request.getRemoteAddr());
 // 打印请求入参
 log.info("Request Args   : {}",joinPoint.getArgs());

}

private void HandleAf(Object proceed){
 // 打印出参
 log.info("Response: {}", JSON.toJSONString( proceed.toString()));
}


 }
