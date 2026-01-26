package com.example.advance.user.controller;

import com.example.advance.common.utils.JwtUtil;
import com.example.advance.user.model.request.UpdateUserEmailRequest;
import com.example.advance.user.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/user")
@Slf4j
public class UserController {

    private final JwtUtil jwtUtil;
    private final UserService userService;

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/get")
    public String getUserInfo(@AuthenticationPrincipal User user) {

        log.info(user.getUsername());
        return user.getUsername();
    }

    @GetMapping("/validate")
    public ResponseEntity<Boolean> checkValidate(HttpServletRequest request) {

        String authorizationHeader = request.getHeader("Authorization");

        String jwt = authorizationHeader.substring(7);

        Boolean validate = jwtUtil.validateToken(jwt);

        return ResponseEntity.ok(validate);
    }

    // 토큰 복호화 테스트
    @GetMapping("/username")
    public ResponseEntity<String> getUsername(HttpServletRequest request) {

        String authorizationHeader = request.getHeader("Authorization");

        String jwt = authorizationHeader.substring(7);

        String username = jwtUtil.extractUsername(jwt);

        return ResponseEntity.ok(username);
    }

    @PutMapping("/{username}/email")
    public ResponseEntity<String> updateEmail(@PathVariable String username, @RequestBody UpdateUserEmailRequest request) {
        log.info(" 3번째 : interceptor를 통과 후 controller 로직 수행 ");

        userService.updateUserEmail(username,request.getEmail());

        log.info(" 7번째 : controller 수행 완료 ");

        return ResponseEntity.ok("수정완료");
    }

    // 이메일을 수정하는 것은 본인만 가능하죠?
}
