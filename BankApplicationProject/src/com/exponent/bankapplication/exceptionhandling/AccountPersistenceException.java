package com.exponent.bankapplication.exceptionhandling;

public class AccountPersistenceException extends RuntimeException {

    public AccountPersistenceException(String message, Throwable cause) {
        super(message, cause);
    }
}