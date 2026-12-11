package com.as.textbook.interceptor;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * 登录权限拦截器
 * 拦截需要登录才能访问的请求，未登录则重定向到登录页
 */
@Component
public class LoginInterceptor implements HandlerInterceptor {

    /**
     * 在请求处理前执行
     * 检查session中是否有已登录用户信息
     */
    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        HttpSession session = request.getSession();
        Object loginUser = session.getAttribute("loginUser");

        if (loginUser == null) {
            // 未登录，重定向到登录页
            response.sendRedirect(request.getContextPath() + "/login");
            return false;
        }
        // 已登录，放行
        return true;
    }
}
