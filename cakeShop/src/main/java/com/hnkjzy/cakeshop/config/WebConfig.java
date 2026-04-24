package com.hnkjzy.cakeshop.config;

import com.hnkjzy.cakeshop.interceptor.LoginInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private LoginInterceptor loginInterceptor;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOriginPatterns("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(loginInterceptor)
                .addPathPatterns("/api/cart/**", "/api/orders/**") //                                  
                .excludePathPatterns("/api/users/login", "/api/users/register", "/api/products/**");
    }

//    @Override
//    public void addResourceHandlers(ResourceHandlerRegistry registry) {
//        // 意思是：当遇到以 /local-images/ 开头的网络请求时，Spring Boot 会自动去本地 D:/图片/ 目录下找文件
//        // 注意：路径最后的斜杠 / 一定要加上
//        registry.addResourceHandler("/local-images/**")
//                .addResourceLocations("file:D:/图片/1/");
//    }
}
