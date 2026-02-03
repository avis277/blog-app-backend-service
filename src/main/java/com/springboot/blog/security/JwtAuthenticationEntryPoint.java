package com.springboot.blog.security;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {      //JwtAuthenticationEntryPoint class it handles the whenever an exception is thrown due to an unauthorize user trying to access a resource that requires authentication
    @Override
    public void commence(HttpServletRequest request,                //this commence method is called whenever an exception is thrown due to an unauthorize user trying to access a resource that requires authentication
                         HttpServletResponse response,
                         AuthenticationException authException) throws IOException, ServletException {

        response.sendError(HttpServletResponse.SC_UNAUTHORIZED,authException.getMessage());        //sc means status code i.e. 401
    }
}
