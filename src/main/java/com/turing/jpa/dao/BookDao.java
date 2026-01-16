package com.turing.jpa.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import com.turing.jpa.model.entity.Book;

//does not need to write @Repository, Inside of CrudRepository auto know that 
public interface BookDao extends JpaRepository<Book, Long>{ // Book is entity name , Long is type of primary key

}
