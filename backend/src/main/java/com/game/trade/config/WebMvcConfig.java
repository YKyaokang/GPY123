package com.game.trade.config;

import com.game.trade.interceptor.AdminInterceptor;
import com.game.trade.interceptor.UserInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

 @Override
 public void addInterceptors(InterceptorRegistry registry) {
 registry.addInterceptor(new AdminInterceptor())
 .addPathPatterns("/api/admin/**");

 registry.addInterceptor(new UserInterceptor())
 .addPathPatterns("/api/user/**");
 }

 @Override
 public void addCorsMappings(CorsRegistry registry) {
 registry.addMapping("/**")
 .allowedOriginPatterns("*")
 .allowedMethods("GET", "POST", "PUT", "DELETE")
 .allowCredentials(true)
 .maxAge(3600);
 }
}
