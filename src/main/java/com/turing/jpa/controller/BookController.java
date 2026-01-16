package com.turing.jpa.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.turing.jpa.dto.BookDto;
import com.turing.jpa.model.entity.Movie;
import com.turing.jpa.service.BookService;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/book")
public class BookController {
	
	@Autowired 
	BookService bookService;
	
	@GetMapping
	@Transactional	
	public List<BookDto> getAllBooks(){
		return this.bookService.getallBook();
	}
}
