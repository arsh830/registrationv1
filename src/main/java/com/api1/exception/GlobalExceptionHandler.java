package com.api1.exception;

import com.api1.payload.ErrorDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.Date;

@ControllerAdvice
public class GlobalExceptionHandler {


@ExceptionHandler(ResourceNotFoundException.class)


    public ResponseEntity<ErrorDto> resourceNotFoundException(
         ResourceNotFoundException r , WebRequest request
    ) {

    ErrorDto error = new ErrorDto(r.getMessage(), new Date(),request.getDescription(false));
    ResponseEntity<ErrorDto> errorDtoResponseEntity = new ResponseEntity<ErrorDto>(r.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    return errorDtoResponseEntity;

    }
    @ExceptionHandler(Exception.class)

    public ResponseEntity<String> handleGlobalException(
            Exception e
    ){
    return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
