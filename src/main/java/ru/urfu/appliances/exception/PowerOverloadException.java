package ru.urfu.appliances.exception;

public class PowerOverloadException extends RuntimeException {
    public PowerOverloadException(String message) {
        super(message);
    }
}
