package com.example.travelbooking.client;

public class ExpediaApiException extends RuntimeException {
    public ExpediaApiException(String message, Throwable cause) {
        super(message, cause);
    }
}