package com.example.sira.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
public class InsuranceException extends RuntimeException{

    public InsuranceException(String message){
        super(message);
    }

}
