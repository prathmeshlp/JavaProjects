package com.exponent.bankapplication.exceptionhandling;

public class AccountLimitExceededException extends RuntimeException {

    public AccountLimitExceededException(String message) {
        super(message);
    }
}