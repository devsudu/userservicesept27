package dev.sudu.userservicesept27.advices;

import dev.sudu.userservicesept27.dtos.ApiResponse;
import dev.sudu.userservicesept27.models.Status;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionAdvice {
    @ExceptionHandler(Exception.class)
    public ApiResponse<Object> exceptionHandler(Exception e) {
        return new ApiResponse<>(Status.FAILURE.toString(), HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
    }
}
