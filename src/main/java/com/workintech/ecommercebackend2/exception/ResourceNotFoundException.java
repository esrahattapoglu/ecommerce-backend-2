package com.workintech.ecommercebackend2.exception;

import org.springframework.http.HttpStatus;

public class ResourceNotFoundException extends EcommerceException {

    public ResourceNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
