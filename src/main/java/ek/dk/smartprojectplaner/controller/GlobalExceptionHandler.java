package ek.dk.smartprojectplaner.controller;

import ek.dk.smartprojectplaner.exception.DatabaseOperationException;
import ek.dk.smartprojectplaner.exception.DuplicateIdException;
import ek.dk.smartprojectplaner.exception.NotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class GlobalExceptionHandler {

    // returnerer 500.html når der bliver smidt en DatabaseOperationException (typisk efter en DataAccessException gribes)
    @ExceptionHandler(DatabaseOperationException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String handleDatabaseOperation(DatabaseOperationException  e, Model model) {
        model.addAttribute("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        model.addAttribute("error", HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase());
        model.addAttribute("message", e.getMessage());
        return "error/500";
    }

    // returnerer 404.html når der bliver smidt en NotFoundException (typisk efter en EmptyResultDataAccessException gribes)
    @ExceptionHandler(NotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleNotFound(NotFoundException e, Model model) {
        model.addAttribute("status", HttpStatus.NOT_FOUND.value());
        model.addAttribute("error", HttpStatus.NOT_FOUND.getReasonPhrase());
        model.addAttribute("message", e.getMessage());
        return "error/404";
    }

    // returnerer 500.html når der bliver smidt en DuplicateIdException (typisk efter en DataIntegrityViolationException gribes)
    @ExceptionHandler(DuplicateIdException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String handleDuplicateId(DuplicateIdException e, Model model) {
        model.addAttribute("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        model.addAttribute("error", HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase());
        model.addAttribute("message", e.getMessage());
        return "error/500";
    }
}
