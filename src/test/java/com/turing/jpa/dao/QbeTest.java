package com.turing.jpa.dao;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.ExampleMatcher.StringMatcher;
import org.springframework.test.annotation.Rollback;

import com.turing.jpa.model.entity.Movie;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@Rollback(false)
public class QbeTest {
	@Autowired
	MovieRepository movieDao;
	
//	@Test
	void testWithGenre() {
		Movie movie = new Movie();
		movie.setGenre("horror"); // 1.
		movie.setYear(2010L);
		Example<Movie> example = Example.of(movie);// 2.
		List<Movie> movies = this.movieDao.findAll(example);// 3. 
		movies.forEach(System.err::println); 
	}
	
	@Test
	void testMovieTitleStartWith() {
		Movie movie = new Movie();
		movie.setTitle("Movie");
		
		ExampleMatcher matcher = ExampleMatcher.matching().withStringMatcher(StringMatcher.STARTING); 
		Example<Movie> example = Example.of(movie,matcher);// 2.
		List<Movie> movies = this.movieDao.findAll(example);// 3. 
		movies.forEach(System.err::println); 
	}

}
 