package com.jcaa.usersmanagement.domain.exception;

public class TutoriaNotFoundException extends RuntimeException {
    public TutoriaNotFoundException(String message) {
        super(message);
    }
}