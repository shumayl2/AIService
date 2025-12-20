package com.fitness.UserService.Exception;


import com.fitness.UserService.payload.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public static ResponseEntity<ApiResponse> getException(ResourceNotFoundException ex){
        String message = ex.getMessage();

        ApiResponse build = ApiResponse.builder()
                .message(message)
                .status(true)
                .response(HttpStatus.OK)
                .build();

        return new ResponseEntity<ApiResponse>(build,HttpStatus.OK);

    }
}
