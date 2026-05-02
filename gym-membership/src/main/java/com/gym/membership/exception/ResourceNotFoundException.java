package com.gym.membership.exception;

// Thrown when a requested resource (member / plan / membership) is not found
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
