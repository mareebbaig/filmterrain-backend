package com.filmterrain.app.util;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.HashMap;
import java.util.Map;

public class ErrorResponseUtil {

    public static Map<String, Object> createErrorResponse(String error, String message, int status) {
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("error", error);
        errorResponse.put("message", message);
        errorResponse.put("status", status);
        errorResponse.put("timestamp", System.currentTimeMillis());
        return errorResponse;
    }

    public static Map<String, Object> createSuccessResponse(Object data, String message) {
        Map<String, Object> successResponse = new HashMap<>();
        successResponse.put("success", true);
        successResponse.put("message", message);
        successResponse.put("data", data);
        successResponse.put("timestamp", System.currentTimeMillis());
        return successResponse;
    }

    public static ResponseEntity<Map<String, Object>> handleAuthenticationException(Exception e) {
        System.err.println("Authentication error: " + e.getMessage());
        
        if (e instanceof BadCredentialsException || e instanceof UsernameNotFoundException) {
            Map<String, Object> errorResponse = createErrorResponse(
                "Authentication failed", 
                "Invalid email or password", 
                HttpStatus.UNAUTHORIZED.value()
            );
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
        }
        
        // Default to server error for unknown authentication issues
        Map<String, Object> errorResponse = createErrorResponse(
            "Internal server error", 
            "An unexpected error occurred", 
            HttpStatus.INTERNAL_SERVER_ERROR.value()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }

    /**
     * Handles generic exceptions
     */
    public static ResponseEntity<Map<String, Object>> handleGenericException(Exception e, String operation) {
        System.err.println(operation + " error: " + e.getMessage());
        
        Map<String, Object> errorResponse = createErrorResponse(
            "Internal server error", 
            "An unexpected error occurred during " + operation, 
            HttpStatus.INTERNAL_SERVER_ERROR.value()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }

    /**
     * Handles not found exceptions
     */
    public static ResponseEntity<Map<String, Object>> handleNotFoundException(String resource, String identifier) {
        System.err.println(resource + " not found: " + identifier);
        
        Map<String, Object> errorResponse = createErrorResponse(
            "Resource not found", 
            resource + " not found", 
            HttpStatus.NOT_FOUND.value()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    /**
     * Handles unauthorized access exceptions
     */
    public static ResponseEntity<Map<String, Object>> handleUnauthorizedException(String message) {
        System.err.println("Unauthorized access: " + message);
        
        Map<String, Object> errorResponse = createErrorResponse(
            "Unauthorized", 
            message != null ? message : "You are not authorized to perform this action", 
            HttpStatus.UNAUTHORIZED.value()
        );
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
    }

    /**
     * Handles bad request exceptions
     */
    public static ResponseEntity<Map<String, Object>> handleBadRequestException(String message) {
        System.err.println("Bad request: " + message);
        
        Map<String, Object> errorResponse = createErrorResponse(
            "Bad request", 
            message != null ? message : "Invalid request parameters", 
            HttpStatus.BAD_REQUEST.value()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    /**
     * Creates a success response entity
     */
    public static ResponseEntity<Map<String, Object>> createSuccessResponseEntity(Object data, String message) {
        Map<String, Object> successResponse = createSuccessResponse(data, message);
        return ResponseEntity.ok(successResponse);
    }

    /**
     * Creates a simple success response entity with just the data
     */
    public static <T> ResponseEntity<T> createSimpleSuccessResponse(T data) {
        return ResponseEntity.ok(data);
    }
}
