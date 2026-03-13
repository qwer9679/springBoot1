package com.rookies3.MySpringbootLab.hw2.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class DefaultExceptionAdvice extends RuntimeException {
    // 비즈니스 예외 처리
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorObject> handleBusinessException(BusinessException e) {

        ErrorObject error = new ErrorObject(
                e.getStatus().value(),
                e.getMessage()
        );

        return new ResponseEntity<>(error, e.getStatus());
    }

    // 유효성 검증 오류 처리
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorObject> handleValidationException(MethodArgumentNotValidException e) {

        String message = e.getBindingResult()
                .getFieldError()
                .getDefaultMessage();

        ErrorObject error = new ErrorObject(
                400,
                message
        );

        return ResponseEntity.badRequest().body(error);
    }

    // 기타 예외 처리
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorObject> handleException(Exception e) {

        ErrorObject error = new ErrorObject(
                500,
                "Internal Server Error"
        );

        return ResponseEntity.internalServerError().body(error);
    }
}
