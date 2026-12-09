package com.exceptionhandling;

public class InvalidOwnerNameException extends RuntimeException {

    public InvalidOwnerNameException(String message) {
        super(message);
    }
}
