package com.taskmanagement.system.Exception;

public class BadRequestException extends RuntimeException{

	public BadRequestException(String message) {
        super(message);
    }
}
