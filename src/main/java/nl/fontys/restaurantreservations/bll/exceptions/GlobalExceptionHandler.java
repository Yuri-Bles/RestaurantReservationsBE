package nl.fontys.restaurantreservations.bll.exceptions;

import nl.fontys.restaurantreservations.api.dtos.ApiMessage;
import nl.fontys.restaurantreservations.bll.services.ResponseEntityCreator;

import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiMessage> handleGeneralException(Exception ex) {
        return ResponseEntityCreator.returnResponseEntity(
                500,
                "Something went wrong internally, please try again later",
                ex.getMessage()
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiMessage> handleValidationErrors(
            MethodArgumentNotValidException exception)
    {
        List<String> errors = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .toList();

        return ResponseEntityCreator.returnResponseEntity(400, "Validation failed.", errors);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiMessage> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntityCreator.returnResponseEntity(400, ex.getMessage());
    }

    @ExceptionHandler(TableNotFoundException.class)
    public ResponseEntity<ApiMessage> handleNotFound(TableNotFoundException ex) {
        return ResponseEntityCreator.returnResponseEntity(404, ex.getMessage());
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ApiMessage> handleNotFound(InvalidCredentialsException ex) {
        return ResponseEntityCreator.returnResponseEntity(401, ex.getMessage());
    }

    @ExceptionHandler(EmptyTableListException.class)
    public ResponseEntity<ApiMessage> handleEmptyList(EmptyTableListException ex) {
        return ResponseEntityCreator.returnResponseEntity(500, ex.getMessage());
    }

    @ExceptionHandler(TableNumberAlreadyInUseException.class)
    public ResponseEntity<ApiMessage> handleAlreadyInUse(TableNumberAlreadyInUseException ex) {
        return ResponseEntityCreator.returnResponseEntity(400, ex.getMessage());
    }
}
