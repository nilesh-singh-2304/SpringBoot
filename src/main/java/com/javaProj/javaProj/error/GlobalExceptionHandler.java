package com.javaProj.javaProj.error;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<ApiError> handleUsernameNotFoundException(UsernameNotFoundException exception){

        ApiError apiError = new ApiError("Username Not found : "+exception.getLocalizedMessage() , HttpStatus.NOT_FOUND , LocalDateTime.now());


        return new ResponseEntity<>(apiError , HttpStatus.NOT_FOUND);
    }

    //yha hm hr type k exceptions k lie ek global handler ka use kr skte hh 
    //like AccessDeniedException , and etc etc;

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiError> handleAccessDeniedException(AccessDeniedException exception){
        ApiError apiError = new ApiError("Access Denied : "+exception.getLocalizedMessage() , HttpStatus.FORBIDDEN , LocalDateTime.now());
        return new ResponseEntity<>(apiError , HttpStatus.FORBIDDEN);
    }
}

//ab errors bhi alg alg layers m aa rha hota h , yha p erros handle ho jyenge in filter layer pr agr hm chahate hh i mvc layer m bhi ese he handle ho jye exception thent we
