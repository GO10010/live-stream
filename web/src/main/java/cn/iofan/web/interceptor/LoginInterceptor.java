package cn.iofan.web.interceptor;


import org.springframework.util.ObjectUtils;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * 登录拦截器
 */
public class LoginInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        HttpSession session = request.getSession();
        Object loginUserId = session.getAttribute("loginUserId");
        if (ObjectUtils.isEmpty(loginUserId)) {
            response.sendRedirect("/login");
            return false;
        }
        return true;
    }
}
