package com.vti.project_e_commerce.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalHandlerException {

    //Lỗi do nghiệp vụ (Service)
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<?> businessExceptionHandler(BusinessException ex) {
        Map<String, String> errors = new HashMap<>();   //Map: nơi chứa thông tin(key-value)
        errors.put("status", String.valueOf(ex.getStatus()));   //đổi số 404 thành chuỗi
        errors.put("message", ex.getMessage());                 //lấy thông báo
        return new ResponseEntity<>(errors, HttpStatus.valueOf(ex.getStatus()));
    }

    //Lỗi do dữ liệu gửi lên (controller, form, request)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> validHandler(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        errors.put("status", "400");
        for (FieldError e : ex.getBindingResult().getFieldErrors()) {
            errors.put(e.getField(), e.getDefaultMessage());
        }
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

    //Bắt các trường hợp sai Enum trong @RequestBody
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<?> notReadableHandler(HttpMessageNotReadableException ex) {
        Map<String, String> errors = new HashMap<>();
        errors.put("status", "400");
        errors.put("message", "Dữ liệu JSON không hợp lệ");
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> exceptionHandler(Exception ex) {
        ex.printStackTrace();
        Map<String, String> errors = new HashMap<>();
        errors.put("status", "500");
        errors.put("message", "Lỗi hệ thống");
        return new ResponseEntity<>(errors, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
