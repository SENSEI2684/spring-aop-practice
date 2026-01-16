package com.turing.jpa.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import com.turing.jpa.dao.BookDao;
import com.turing.jpa.dto.BookDto;
import com.turing.jpa.model.entity.Book;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
public class BookServiceTest {
	
	@MockitoBean// that Mock is came form spring-boot-starter-test of dependency
	BookDao bookDao;
	
	@Autowired
	BookService bookService;
	
	List<Book>books;
	@BeforeEach // we can change mock behavior in @BeforeEach
	public void setup() {
		log.info("BeforeEach run brfore every test");
		 this.books = new ArrayList<>();
		 Book b1 = new Book();
		 b1.setIdbook(1L);
		 b1.setAuthor("Author 1");
		 b1.setTitle("Title 1");
		 b1.setPrice(100L);
		 this.books.add(b1);
		 
		 Book b2 = new Book();
		 b2.setIdbook(2L);
		 b2.setAuthor("Author 2");
		 b2.setTitle("Title 2");
		 b2.setPrice(200L);
		 this.books.add(b2);
	}
	
//	@Test
//	public void testgetAllBook() { // this code is integration test because it connect with real DB
//		List<BookDto> books = this.bookService.getallBook();// when doing test the getallBook() will call the findAll() from BookServiceImpl so we need to make dummy.
//		log.info("Size " + books.size());
//	}
	
	@Test
	public void testgetAllBook() {
//		MockitoAnnotations.openMocks(this);// this code is not necessary because we are testing Spring it is only for normal java mock
		Mockito.when(this.bookDao.findAll()).thenReturn(this.books);// this code is fake dummy if call bookDao.findAll() instead of use form DB, make this thenReturn(this.books)
//		List<Book> bookbyDao = this.bookDao.findAll();
//		log.info("call from bookbyDao " + bookbyDao.size());
		
		
		List<BookDto> books = this.bookService.getallBook();//this code still call DB
		log.info("Size " + books.size());
		assertEquals(2, books.size());
		
	}
}
