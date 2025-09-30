package com.talentminds.lmsbackend.exception;

public class PhoneNotFoundException extends RuntimeException{
    public PhoneNotFoundException(String message){
        super(message);
    }
}
