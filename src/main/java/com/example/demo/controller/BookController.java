package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Book;
import com.example.demo.service.BookService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/book")
public class BookController {
	@Autowired
	private BookService service;
	
	@PostMapping("/create")
	public ResponseEntity<Book>saveBook(@Valid @RequestBody Book b){
		Book book=service.saveBook(b);
		return ResponseEntity.status(201).body(book);
	}
	
	@GetMapping("/get/{id}")
	public ResponseEntity<Book>getById(@PathVariable int id){
		Book book=service.getById(id);
		return ResponseEntity.ok(book);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<Book>updateById(@RequestBody Book b,@PathVariable int id){
		Book book=service.updateById(b,id);
		return ResponseEntity.status(200).body(book);
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<List<Book>>GetAll(){
		List<Book>book=service.getAll();
		return ResponseEntity.ok(book);
	}
	
	@DeleteMapping("delete/{id}")
	public ResponseEntity<Void>DeleteById(@PathVariable int id){
		service.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}
