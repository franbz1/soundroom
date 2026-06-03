package com.disenofinal.soundroom.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponseDTO> handleBusinessException(BusinessException ex, WebRequest request) {
        ErrorResponseDTO error = new ErrorResponseDTO();
        error.setCodigo("BAD_REQUEST");
        error.setMensaje(ex.getMessage());
        error.setTimestamp(LocalDateTime.now());
        error.setRuta(request.getDescription(false).replace("uri=", ""));
        error.setErroresDetalle(null);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDTO> handleValidationException(MethodArgumentNotValidException ex, WebRequest request) {
        List<String> detalles = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(fieldError -> fieldError.getField() + ": " + fieldError.getDefaultMessage())
                .collect(Collectors.toList());

        ErrorResponseDTO error = new ErrorResponseDTO();
        error.setCodigo("VALIDATION_ERROR");
        error.setMensaje("Errores de validacion en los datos enviados");
        error.setTimestamp(LocalDateTime.now());
        error.setRuta(request.getDescription(false).replace("uri=", ""));
        error.setErroresDetalle(detalles);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ErrorResponseDTO> handleNoSuchElementException(NoSuchElementException ex, WebRequest request) {
        ErrorResponseDTO error = new ErrorResponseDTO();
        error.setCodigo("NOT_FOUND");
        error.setMensaje("Recurso no encontrado");
        error.setTimestamp(LocalDateTime.now());
        error.setRuta(request.getDescription(false).replace("uri=", ""));
        error.setErroresDetalle(List.of(ex.getMessage()));

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleGenericException(Exception ex, WebRequest request) {
        ErrorResponseDTO error = new ErrorResponseDTO();
        error.setCodigo("INTERNAL_ERROR");
        error.setMensaje("Error interno del servidor");
        error.setTimestamp(LocalDateTime.now());
        error.setRuta(request.getDescription(false).replace("uri=", ""));
        error.setErroresDetalle(List.of(ex.getMessage()));

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
