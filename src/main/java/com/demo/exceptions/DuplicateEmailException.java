package com.demo.exceptions;

public class DuplicateEmailException  extends JobApplicationException{
	public DuplicateEmailException(String message) {
        super(message);
    }

}
