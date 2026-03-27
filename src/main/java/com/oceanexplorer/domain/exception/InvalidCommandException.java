// FILE: src/main/java/com/oceanexplorer/domain/exception/InvalidCommandException.java
package com.oceanexplorer.domain.exception;

/**
 * Exception thrown when an unrecognized command character is provided.
 */
public class InvalidCommandException extends RuntimeException {
    public InvalidCommandException(String message) {
        super(message);
    }
}
