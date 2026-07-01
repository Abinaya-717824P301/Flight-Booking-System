package com.wipro.flight.util;

public class InvalidInputException extends Exception{
	private static final long serialVersionUID = 1L;
	 public InvalidInputException(String msg) {
		 super(msg);
	 }
	 
	 @Override
	 public String toString() {
		 return getMessage();
	 }
}
