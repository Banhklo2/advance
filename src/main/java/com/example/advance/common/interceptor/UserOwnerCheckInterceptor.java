package com.example.advance.common.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

@Slf4j
@Component
public class UserOwnerCheckInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws IOException {

        // 1. 현재 로그인한 사용자 이름을 꺼내야 합니다.
        // -> JwtFilter에서 넣어준 현재 로그인 사용자 꺼내기
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = auth.getName();

        // 2. 요청한 URL에서 -> /api/user/{username}/email에서 어떤 username을 넣어 줬는지 추출하기
        String path = request.getRequestURI(); // api/user/방효경/email
        String decodePath = URLDecoder.decode(path, StandardCharsets.UTF_8);

        String[] parts = decodePath.split("/");
        String username = parts[parts.length - 2];

        // 3. 로그인한 사용자와 이메일 변경을 하려는 사용자가 일치하는지 검사를 해줍니다.

        // 4. 일치하지 않는 경우 접근 거부
        if(!currentUsername.equals(username)) {
            log.info("소유자가 아닙니다. 접근 거부");
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "소유자만 수정할 수 있습니다.");
            return false;
        }

        log.info(" 2번째 : interceptor에서 controller 들어가기 전 마지막 권한 검사 실행 ");

        // 5. 일치하는 경우 접근 허용
        return true;
    }
}
