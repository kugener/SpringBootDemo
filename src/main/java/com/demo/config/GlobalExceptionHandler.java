package com.demo.config;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * 🛡️ 全局异常处理器
 * 
 * 当任何 Controller 中抛出异常时，都会在这里被捕获处理，
 * 返回统一的错误格式给前端，而不是返回丑陋的 500 错误页面。
 * 
 * @RestControllerAdvice = @ControllerAdvice + @ResponseBody
 * 它会拦截所有 Controller 中抛出的异常。
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 处理参数校验失败的异常
     * 当 @Valid 校验不通过时，Spring 会抛出 MethodArgumentNotValidException
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String, Object> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, Object> response = new HashMap<>();
        response.put("code", 400);
        
        // 拼接所有校验失败的信息
        StringBuilder sb = new StringBuilder("参数校验失败：");
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            sb.append(error.getField())
              .append("(")
              .append(error.getDefaultMessage())
              .append("); ");
        });
        response.put("message", sb.toString());
        return response;
    }

    /**
     * 处理业务异常
     * Service 层中 throw new RuntimeException(...) 的异常会被这里捕获
     */
    @ExceptionHandler(RuntimeException.class)
    public Map<String, Object> handleBusiness(RuntimeException ex) {
        Map<String, Object> response = new HashMap<>();
        response.put("code", 500);
        response.put("message", ex.getMessage());
        return response;
    }

    /**
     * 兜底异常处理
     * 所有未被上面捕获的异常，都会到这里
     */
    @ExceptionHandler(Exception.class)
    public Map<String, Object> handleAll(Exception ex) {
        Map<String, Object> response = new HashMap<>();
        response.put("code", 500);
        response.put("message", "服务器内部错误：" + ex.getMessage());
        return response;
    }
}