package com.example.advance.common.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class TimeCheckAop {

    // 어떤것을 : userService 하위의 메서드
    // 언제 : 메서드 실행 전후로
    // 어떻게 : executionTime 메서드 안의 내용을 실행하겠다.

    // 메서드 실행 전후로 시간을 비교 분석하는 기능을 만들것임

//    @Around("execution(* com.example.advance.user.service.UserService.*(..))")
//    public Object executionTime(ProceedingJoinPoint joinPoint) throws Throwable {
//
//       // 메서드 실행전
//        long start = System.currentTimeMillis();
//        log.info(" 4번째 서비스 레어어 메서드 실행 전 AOP 로직 수행 ");
//
//        Object result = joinPoint.proceed(); // 실제 메서드 실행 -> Filter의 doFilter
//
//        // 메서드 실행 후
//
//        long end = System.currentTimeMillis();
//
//        log.info(" 6번째 서비스 레이어 메서드 실행 후 AOP 로직 수행");
//
//        log.info("[AOP] {} 실행됨 in {} ms", joinPoint.getSignature(), end - start);
//
//        return result;
//    }

    // 로그인 인증인가용 filter
    // user email 수정하는 것 interceptor 수행이 되는 것임
    // userEmailUpdate 메서드는 AOP 수행이 될것임

    // 요청이 들어옴 -> JwtFilter 통과함 -> OwnerCheckInterceptor ->
    // UserController 접근 -> userService의 userEmailUpdate
    // -> 타겟 대상인 서비스 레이어의 메서드가 실행 전 -> TimeCheckAOP
    // userEmailUpdate 실행이 끝남 -> TimeCheckAop 실행후 로직 수행
    // Controller에서 return 값 넘겨줌
    // jwtFilter 통과해서 postman으로 결과 전달

    @After("execution(* com.example.advance.user.service.UserService.*(..))")
    public void executionTime() throws Throwable {

       log.info("메서드 실행 결과 상관 없이 무조건 실행");
    }
}
