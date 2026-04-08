package org.travel.traveldestinationplanner.exception.user;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.travel.traveldestinationplanner.model.dto.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<ApiResponse<String>> handleNotFound(UsernameNotFoundException ex) {
        return ResponseEntity.status(404).body(new ApiResponse<>(
                false,
                0,
                ex.getMessage(),
                null
        ));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<String>> handleGeneralException(Exception ex) {
        ApiResponse<String> response = new ApiResponse<>(
                false,
                0,
                "An unexpected error occurred: " + ex.getMessage(),
                null
        );
        return ResponseEntity.status(500).body(response);
    }
}
