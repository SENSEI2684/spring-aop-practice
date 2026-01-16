package com.turing.jpa.dao.querymethod;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;


import java.util.Optional;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.test.annotation.Rollback;

import com.turing.jpa.dao.MovieRepository;

import com.turing.jpa.dao.MovieDetailsDao;
import com.turing.jpa.model.entity.Movie;
import com.turing.jpa.model.entity.MovieDetails;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@Rollback(false)
public class MoviePaginationTest {
	
	@Autowired
	MovieRepository movieDao;
	
	@Autowired
	MovieDetailsDao movieDetailDao;
	
//	@Test
	public void testPagination() {
		Pageable page = PageRequest.of(1,5);
		Page<Movie> movies = this.movieDao.findAll(page);
		movies.forEach(System.err::println);
	}
	
	@Test
	public void testPaginationWithSortYear() {
		Pageable page = PageRequest.of(0,5,Sort.by("year"));
		Page<Movie> movies = this.movieDao.findAll(page);
		movies.forEach(System.err::println);
	}
	
	@Test
	public void testPaginationWithSortYearDesc() {
		Pageable page = PageRequest.of(0,5,Sort.by("year").descending());
		Page<Movie> movies = this.movieDao.findAll(page);
		movies.forEach(System.err::println);
	}
	
	
}
