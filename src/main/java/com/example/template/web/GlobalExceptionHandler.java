package com.example.template.web;

import com.example.template.api.ErrorCodes;
import com.example.template.api.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

/**
 * Maps exceptions to the {@link ErrorResponse} JSON shape without leaking internals.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger LOG = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(
            final MethodArgumentNotValidException ex,
            final HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ErrorResponse.failure(
                        ErrorCodes.VALIDATION_FAILED,
                        "Request validation failed",
                        CorrelationSupport.current(request)));
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ErrorResponse> handleStatus(
            final ResponseStatusException ex,
            final HttpServletRequest request) {
        int status = ex.getStatusCode().value();
        String code = switch (status) {
            case 404 -> ErrorCodes.NOT_FOUND;
            case 400 -> ErrorCodes.VALIDATION_FAILED;
            default -> (status >= 400 && status < 500) ? ErrorCodes.REQUEST_ERROR : ErrorCodes.INTERNAL_ERROR;
        };
        String message = ex.getReason() != null ? ex.getReason() : "Request failed";
        return ResponseEntity.status(ex.getStatusCode())
                .body(ErrorResponse.failure(code, message, CorrelationSupport.current(request)));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(final Exception ex, final HttpServletRequest request) {
        LOG.error("Unhandled error", ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ErrorResponse.failure(
                        ErrorCodes.INTERNAL_ERROR,
                        "An unexpected error occurred",
                        CorrelationSupport.current(request)));
    }
}
