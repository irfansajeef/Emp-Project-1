package com.ty.FirstProject.Exception;

import com.ty.FirstProject.Response.ResponseHandler;
import com.ty.FirstProject.Validation.Validation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class Globalexception {
    @ExceptionHandler(Validation.class)
    public ResponseEntity<?> handleValidation(Validation e) {
        return ResponseHandler.generate(
                  e.getError(),
                  "failed",
                   HttpStatus.BAD_REQUEST
         ); }

}
