package org.example.librarymvc.Exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {


    // HANDLE BOOK NOT FOUND EXCEPTION
    @ExceptionHandler(BookNotFoundException.class)
    public String handleBookNotFoundException(
            BookNotFoundException exception) {

        return exception.getMessage();
    }


    // HANDLE DUPLICATE BOOK EXCEPTION
    @ExceptionHandler(BookAlreadyExistsException.class)
    public String handleBookAlreadyExistsException(
            BookAlreadyExistsException exception) {

        return exception.getMessage();
    }
}
