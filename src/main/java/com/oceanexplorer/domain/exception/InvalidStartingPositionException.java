// FILE: src/main/java/com/oceanexplorer/domain/exception/InvalidStartingPositionException.java
package com.oceanexplorer.domain.exception;

/**
 * Exception thrown when a probe is initialized at an invalid position (e.g., out of bounds or on an obstacle).
 */
public class InvalidStartingPositionException extends RuntimeException {
    public InvalidStartingPositionException(String message) {
        super(message);
    }
}
