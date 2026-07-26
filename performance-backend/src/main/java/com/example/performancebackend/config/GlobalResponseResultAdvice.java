package com.example.performancebackend.config;

import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

@RestControllerAdvice
public class GlobalResponseResultAdvice implements ResponseBodyAdvice<Object> {

    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        String className = returnType.getDeclaringClass().getName();
        // 1. 排除 Swagger/Springfox 相关
        if (className.contains("springfox") || className.contains("swagger")) {
            return false;
        }

        // 2. 排除错误处理控制器
        if (className.contains("BasicErrorController")) {
            return false;
        }
        return true;
    }

    @Override
    public Object beforeBodyWrite(Object body, MethodParameter returnType, MediaType selectedContentType,
                                  Class<? extends HttpMessageConverter<?>> selectedConverterType,
                                  ServerHttpRequest request, ServerHttpResponse response) {
        // 如果已经是ApiResponse类型，则直接返回，避免重复包装
        if (body instanceof com.example.performancebackend.common.ApiResponse) {
            return body;
        }
        
        // 包装返回结果
        return com.example.performancebackend.common.ApiResponse.success(body);
    }
}