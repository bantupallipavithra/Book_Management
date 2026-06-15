package com.example.demo.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {

	@ExceptionHandler(BookNotFound.class)
	public ResponseEntity<?>BookNotFound(BookNotFound e){
		return ResponseEntity.status(404).body(e.getMessage());
	}
}
