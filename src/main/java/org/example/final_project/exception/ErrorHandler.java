package org.example.final_project.exception;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.ConstraintViolationException;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.TypeMismatchException;
import org.springframework.http.*;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import tools.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.util.LinkedHashMap;


@ControllerAdvice
public class ErrorHandler extends ResponseEntityExceptionHandler implements AuthenticationEntryPoint, AccessDeniedHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleException(Exception ex){
        var message = "INTERNAL_SERVER_ERROR";
        var errorResponse = new ErrorResponse(message,null);
        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }

   @Override
   protected @Nullable ResponseEntity<Object> handleTypeMismatch(TypeMismatchException ex,
                                                                 HttpHeaders headers, HttpStatusCode status,
                                                                 WebRequest request) {
       var message = "kiểu dữ liệu không hợp lệ cho thuộc tính: " + ex.getPropertyName();
       var details = new LinkedHashMap<String, String>();
       details.put("requiredType", ex.getRequiredType() != null ? ex.getRequiredType().getSimpleName() : "unknown");
       details.put("rejectedValue", ex.getValue() != null ? ex.getValue().toString() : "null");
       var errorResponse = new ErrorResponse(message, details);
       return new ResponseEntity<>(errorResponse, headers, status);
   }

    @Override
    protected ResponseEntity<Object> handleMissingServletRequestParameter(MissingServletRequestParameterException ex,
                                                                          HttpHeaders headers, HttpStatusCode status,
                                                                          WebRequest request) {
        var message = "thiếu tham số yêu cầu: " + ex.getParameterName();
        var errorResponse = new ErrorResponse(message,null);
        return new ResponseEntity<>(errorResponse,headers,status);
    }

    @Override
    protected ResponseEntity<Object> handleHttpMediaTypeNotSupported(HttpMediaTypeNotSupportedException ex,
                                                                     HttpHeaders headers, HttpStatusCode status,
                                                                     WebRequest request) {
        var message = "loại phương tiện " + ex.getContentType() + " không được hỗ trợ";
        var errorResponse = new ErrorResponse(message,null);
        return new ResponseEntity<>(errorResponse,headers,status);
    }

    @Override
    protected ResponseEntity<Object> handleHttpRequestMethodNotSupported(HttpRequestMethodNotSupportedException ex,
                                                                         HttpHeaders headers, HttpStatusCode status,
                                                                         WebRequest request) {
        var message = "phương thức " + ex.getMethod() + " không được hỗ trợ cho tài nguyên này";
        var errorResponse = new ErrorResponse(message,null);
        return new ResponseEntity<>(errorResponse,headers,status);
    }

    @Override
    protected @Nullable ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        var message = "dữ liệu không hợp lệ";
        var details = new LinkedHashMap<String, String>();
                for (var error : ex.getFieldErrors()) {
                    var key = error.getField();
                    var value = error.getDefaultMessage();
                    details.put(key, value);
                }
        var errorResponse = new ErrorResponse(message,details);
        return new ResponseEntity<>(errorResponse,headers,status);

    }
    @ExceptionHandler(value = ConstraintViolationException.class)
    public ResponseEntity<Object> handleConstrainViolation(ConstraintViolationException ex){
        var message = "dữ liệu không hợp lệ";
        var details = new LinkedHashMap<String, String>();
        for (var error : ex.getConstraintViolations() ){
            var key = error.getPropertyPath().toString();
            var value = error.getMessage();
            details.put(key,value);
        }
        var errorResponse = new ErrorResponse(message,details);
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);

    }
    //global security exception handler

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        var message = "Tài khoản không hợp lệ: " + authException.getMessage();
        var errorResponse = new ErrorResponse(message,null);
        var out = response.getOutputStream();
        new ObjectMapper().writeValue(out, errorResponse);
    }
    //global security exception handler
    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException) throws IOException, ServletException {
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        var message = "Không có quyền truy cập tài nguyên này: " + accessDeniedException.getMessage();
        var errorResponse = new ErrorResponse(message,null);
        var out = response.getOutputStream();
        new ObjectMapper().writeValue(out, errorResponse);

    }
}