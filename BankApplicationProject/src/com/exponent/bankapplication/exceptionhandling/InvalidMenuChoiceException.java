package com.exponent.bankapplication.exceptionhandling;

public class InvalidMenuChoiceException extends RuntimeException {

    public InvalidMenuChoiceException(String message) {
        super(message);
    }
}