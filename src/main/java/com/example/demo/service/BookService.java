package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.entity.Book;
import com.example.demo.exception.BookNotFound;
import com.example.demo.repo.BookRepo;

@Service
public class BookService {

	@Autowired
	private BookRepo repo;

	public Book saveBook(Book b) {
		Book book=repo.save(b);
		return book;
	}

	public Book getById(int id) {
		Optional<Book>b=repo.findById(id);
		if(b.isPresent()) {
			return b.get();
		}else {
			throw new BookNotFound("Employee not found with the "+id);
		}
	}

	public Book updateById(Book b, int id) {
		Optional<Book>op=repo.findById(id);
		if(op.isPresent()) {
			Book up=op.get();
			up.setAuthor(b.getAuthor());
			up.setCategory(b.getCategory());
			up.setPrice(b.getPrice());
			up.setTitle(b.getTitle());
			Book book=repo.save(up);
			return book;
		}else {
			throw new BookNotFound("Employee not found with id "+id);
		}
			}

	public List<Book> getAll() {
		return repo.findAll();
	}

	public void deleteById(int id) {
		Optional<Book>op=repo.findById(id);
		if(op.isPresent()) {
			 repo.deleteById(id);
		}else {
			throw new BookNotFound("Employee not found with id "+id);
		}
	}
	
	
}
