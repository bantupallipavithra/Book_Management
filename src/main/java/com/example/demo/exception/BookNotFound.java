package com.example.demo.exception;

public class BookNotFound extends RuntimeException{
	public BookNotFound(String msg) {
		super(msg);
	}

}
