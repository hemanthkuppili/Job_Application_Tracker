package com.demo.exceptions;

public class InvalidCredentialsException extends JobApplicationException  {
	public InvalidCredentialsException(String message) {
        super(message);
    }
}
