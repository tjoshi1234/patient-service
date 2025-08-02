package com.pm.patientservice.exception;

public class EmailAlreadyExists extends Exception{

    private String message;

    public EmailAlreadyExists(String message) {
        super(message);
        this.message = message;
    }
}
