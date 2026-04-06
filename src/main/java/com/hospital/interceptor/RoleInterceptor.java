package com.hospital.interceptor;

import com.hospital.model.User;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class RoleInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("currentUser");
        String uri = request.getRequestURI();

        if (uri.contains("/patient/") && !"patient".equals(user.getRole())) {
            response.sendRedirect(request.getContextPath() + "/" + user.getRole() + "/dashboard");
            return false;
        }
        if (uri.contains("/doctor/") && !"doctor".equals(user.getRole())) {
            response.sendRedirect(request.getContextPath() + "/" + user.getRole() + "/dashboard");
            return false;
        }
        if (uri.contains("/admin/") && !"admin".equals(user.getRole())) {
            response.sendRedirect(request.getContextPath() + "/" + user.getRole() + "/dashboard");
            return false;
        }
        return true;
    }
}