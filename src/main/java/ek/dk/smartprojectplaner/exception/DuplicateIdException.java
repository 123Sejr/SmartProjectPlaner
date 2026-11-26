package ek.dk.smartprojectplaner.exception;

public class DuplicateIdException extends RuntimeException {
    public DuplicateIdException(String message, Throwable cause) {
        super(message, cause);
    }
}
