package com.game.trade.controller.common;

import com.game.trade.common.ApiResponse;
import com.game.trade.common.SessionConst;
import com.game.trade.dto.LoginDTO;
import com.game.trade.entity.Users;
import com.game.trade.entity.Yonghu;
import com.game.trade.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

 private final AuthService authService;

 @PostMapping("/admin/login")
 public ApiResponse<Map<String, Object>> adminLogin(@Validated @RequestBody LoginDTO dto, HttpSession session) {
 Users users = authService.adminLogin(dto.getUsername(), dto.getPassword());
 session.setAttribute(SessionConst.LOGIN_ROLE, SessionConst.ROLE_ADMIN);
 session.setAttribute(SessionConst.LOGIN_ID, users.getId());
 Map<String, Object> result = new HashMap<>();
 result.put("id", users.getId());
 result.put("username", users.getUsername());
 return ApiResponse.success(result);
 }

 @PostMapping("/user/login")
 public ApiResponse<Map<String, Object>> userLogin(@Validated @RequestBody LoginDTO dto, HttpSession session) {
 Yonghu yonghu = authService.userLogin(dto.getUsername(), dto.getPassword());
 session.setAttribute(SessionConst.LOGIN_ROLE, SessionConst.ROLE_USER);
 session.setAttribute(SessionConst.LOGIN_ID, yonghu.getId());
 Map<String, Object> result = new HashMap<>();
 result.put("id", yonghu.getId());
 result.put("username", yonghu.getUsername());
 result.put("name", yonghu.getYonghuName());
 return ApiResponse.success(result);
 }

 @PostMapping("/logout")
 public ApiResponse<Void> logout(HttpSession session) {
 session.invalidate();
 return ApiResponse.success();
 }
}
