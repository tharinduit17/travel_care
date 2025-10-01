package com.example.sira.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class PolicyNotFound extends RuntimeException {

    public PolicyNotFound(String message){
        super(message);
    }

}
