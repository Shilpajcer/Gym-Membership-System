package com.gym.membership.exception;

// Thrown for business rule violations (e.g. duplicate email, already has active membership)
public class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super(message);
    }
}
