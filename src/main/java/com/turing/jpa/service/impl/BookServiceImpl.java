package com.turing.jpa.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.turing.jpa.common.Mapper;
import com.turing.jpa.dao.BookDao;
import com.turing.jpa.dto.BookDto;
import com.turing.jpa.model.entity.Book;
import com.turing.jpa.service.BookService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class BookServiceImpl implements BookService{

	@Autowired
	BookDao bookDao;
	
	@Autowired
	Mapper mapper;
	
	@Override
	public List<BookDto> getallBook() {
		log.info("bookService getAllBook Start");
		List<Book> books = this.bookDao.findAll();
		List<BookDto> book = this.mapper.mapList(books, BookDto.class);
		log.info( "bookServcce getAllBook before Return");
		return book;
	}

}
