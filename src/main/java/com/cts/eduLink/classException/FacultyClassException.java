package com.cts.eduLink.classException;

public class FacultyClassException extends RuntimeException {
    private String http;
    public FacultyClassException(String message) {
        super(message);
        this.http=http;
    }
}
