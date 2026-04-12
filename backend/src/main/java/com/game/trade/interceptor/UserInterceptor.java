package com.game.trade.interceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.game.trade.common.ApiResponse;
import com.game.trade.common.SessionConst;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class UserInterceptor implements HandlerInterceptor {
 @Override
 public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
 Object role = request.getSession().getAttribute(SessionConst.LOGIN_ROLE);
 if (!SessionConst.ROLE_USER.equals(role)) {
 response.setContentType("application/json;charset=UTF-8");
 response.getWriter().write(new ObjectMapper().writeValueAsString(ApiResponse.fail("请先以用户身份登录")));
 return false;
 }
 return true;
 }
}
