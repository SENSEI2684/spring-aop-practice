package com.turing.jpa.dao;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.turing.jpa.model.entity.Book;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
public class BookDaoTest {

	@Autowired
	BookDao bookDao;
	
	//@Test
	public void testSaveBook()  //save
	{
		Book book = new Book();
//		book.setIdbook(2L); //edit
		book.setAuthor("Book3");
		book.setTitle("Title3");
		book.setDescription("Desc3");
		book.setPrice(300L);
		
		this.bookDao.save(book);
	}
	
	@Test
	public void testgetAllBook() // finall
	{
		//Arrange & Act
		List<Book> books = this.bookDao.findAll();
		
		//Assert
		assertTrue(books.size()>0);
		
		for(Book book : books) {
			log.info("Book " + book );
		}
	}
	
	
	//@Transactional//it is need becuase of Transaction for now just remember if test getById use it. 
	@Test
	public void testGetbyId() //findbyId
	{
//		Book book = this.bookDao.getById(1L);
		Optional<Book> book = this.bookDao.findById(1L);// if use with findById() @transactional don't need
		assertEquals("viktor frankl", book.get().getAuthor());
	}
	
	@Test
	public void deletebyId()//deletebyId
	{
		List<Book> books = this.bookDao.findAll();
		int previousSize = books.size();
		this.bookDao.deleteById(3L);
		
		books = this.bookDao.findAll();
		int currentSize = books.size();
		assertTrue(previousSize > currentSize);	
		
	}

}
