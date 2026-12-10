package ek.dk.smartprojectplaner.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// @ResponseStatus blev tilføjet med hjælp og guidance fra AI.
// Angiver, at denne exception skal resultere i HTTP-status 404 (Not Found),
// når den kastes. Det fortæller Spring, at den ønskede ressource ikke blev fundet.
// Uden denne annotation ville exceptionen som udgangspunkt resultere i HTTP-status 500 (Internal Server Error).
@ResponseStatus(HttpStatus.NOT_FOUND)
public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}
