package com.nhnacademy.library.core.advice;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.Map;

/**
 * REST API 전용 예외 핸들러 (/api/** 컨트롤러만)
 */
@Slf4j
@RestControllerAdvice(basePackages = "com.nhnacademy.library.front.web")
public class GlobalExceptionHandler {

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<Void> handleNotFound(NoResourceFoundException e) {
        return ResponseEntity.notFound().build();
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleException(Exception e) {
        log.error("API 요청 처리 실패", e);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(Map.of("error", toUserMessage(e)));
    }

    private String toUserMessage(Exception e) {
        String message = e.getMessage() != null ? e.getMessage() : e.getClass().getSimpleName();
        if (message.contains("504") || message.contains("timeout") || message.contains("Timeout")) {
            return "Ollama 서버 응답 시간 초과(504). 1~2분 후 다시 시도하세요.";
        }
        return "서버 오류: " + message;
    }
}