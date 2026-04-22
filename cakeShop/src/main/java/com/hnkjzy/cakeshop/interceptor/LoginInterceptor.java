package com.hnkjzy.cakeshop.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import java.util.logging.Logger;

@Component
public class LoginInterceptor implements HandlerInterceptor {
    
    private static final Logger logger = Logger.getLogger(LoginInterceptor.class.getName());

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //                                                   ?Header              token      ?Session  ?        //                 Demo                          localStorage                                            token  ?        //                                                                                                                 token         ?        
        String uri = request.getRequestURI();
        logger.info("[LoginInterceptor]             : " + uri);
        
        //                          (                         userId         ?
        //                                 ?401
        return true; 
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
    }
}
