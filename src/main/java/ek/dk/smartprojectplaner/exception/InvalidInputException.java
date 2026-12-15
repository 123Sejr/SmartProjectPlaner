package ek.dk.smartprojectplaner.exception;

// Ikke implementeret pt. Var intenderet til at tjekke emailadresser ved oprettelse af en bruger.
public class InvalidInputException extends RuntimeException {
    public InvalidInputException(String message) {
        super(message);
    }
}
