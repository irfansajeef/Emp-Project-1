package com.ty.FirstProject.Response;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class ResponseHandler {
    public static <T>ResponseEntity<?>generate(T data, String message, HttpStatus status) {
        Map<String, Object> response = new HashMap<>();
        response.put("data", data);
        response.put("Message",message);
        response.put("status", status.value());
        return new ResponseEntity<>(response,status);
    }
}
