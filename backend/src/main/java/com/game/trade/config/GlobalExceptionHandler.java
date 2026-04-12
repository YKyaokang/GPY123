package com.game.trade.config;

import com.game.trade.common.ApiResponse;
import com.game.trade.common.BizException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

 @ExceptionHandler(BizException.class)
 public ApiResponse<Void> handleBiz(BizException e) {
 return ApiResponse.fail(e.getMessage());
 }

 @ExceptionHandler(MethodArgumentNotValidException.class)
 public ApiResponse<Void> handleValid(MethodArgumentNotValidException e) {
 String msg = e.getBindingResult().getFieldError() == null
 ? "参数校验失败"
 : e.getBindingResult().getFieldError().getDefaultMessage();
 return ApiResponse.fail(msg);
 }

 @ExceptionHandler(Exception.class)
 public ApiResponse<Void> handleEx(Exception e) {
 return ApiResponse.fail("系统异常: " + e.getMessage());
 }
}
