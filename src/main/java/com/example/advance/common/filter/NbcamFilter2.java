package com.example.advance.common.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Order(2)
public class NbcamFilter2 extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // 요청이 들어올 때 실행되는 부분
        // System.out.println("NbcamFilter2로 들어감");

        filterChain.doFilter(request,response);
        // FilterChain 안에 들어있는 Filter를 실행시켜라

        // 요청이 나갈 때 실행되는 부분
        // System.out.println("NbcamFilter2로 나감");

    }

    // 요청이 들어옴 -> NbcamFilter -> NbcamFilter2 -> UserController -> NbcamFilter2 -> NbcamFilter
}
