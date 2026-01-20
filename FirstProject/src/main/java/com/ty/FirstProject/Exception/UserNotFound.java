package com.ty.FirstProject.Exception;

public class UserNotFound extends
    RuntimeException {
        public UserNotFound(String message) {
            super(message);
        }
    }
