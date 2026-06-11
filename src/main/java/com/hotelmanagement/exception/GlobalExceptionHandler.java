package com.hotelmanagement.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public String handleBusinessException(
            BusinessException exception,
            Model model) {

        model.addAttribute(
                "errorMessage",
                exception.getMessage()
        );

        return "errors/error";
    }

    @ExceptionHandler(Exception.class)
    public String handleGenericException(
            Exception exception,
            Model model) {

        exception.printStackTrace();

        model.addAttribute(
                "errorMessage",
                exception.getClass().getName()
                        + " : "
                        + exception.getMessage()
        );

        return "errors/error";
    }
}