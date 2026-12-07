package com.incidentresponse.auth;

public class TooManyAttemptsException extends RuntimeException {

    public TooManyAttemptsException() {
        super("Too many failed sign-in attempts");
    }
}
