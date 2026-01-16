package com.turing.jpa.dao.querymethod;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;


import java.util.Optional;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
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
public class MovieQueryMethodTest {
	
	@Autowired
	MovieRepository movieDao;
	
	@Autowired
	MovieDetailsDao movieDetailDao;
	
//	@Test
	public void testFindByYear() {
		List<Movie> movies = this.movieDao.findByYear(2021L);
		movies.forEach(System.err::println);
		
		for(Movie movie : movies) {
			log.info(""+movie);
		}
	}
	
//	@Test
	public void testfindByGenreIn() {
		List<String> genres = new ArrayList<String>();
		genres.add("Sci_fi");
		genres.add("Horror");
		List<Movie> movies = this.movieDao.findByGenreIn(genres);
		movies.forEach(System.err::println);
		
	}
	
//	@Test
	public void findFirst2ByGenre() {
		List<Movie> movies = this.movieDao.findFirst2ByGenre("drama");
		movies.forEach(System.err::println);
		
	}

	
//	@Test
	public void testfindByYearGreaterThan() {
		List<Movie> movies = this.movieDao.findByYearGreaterThan(2001L);
		movies.forEach(System.err::println);
		
	}
	
//	@Test
	public void testfindByYearBetween() {
		List<Movie> movies = this.movieDao.findByYearBetween(2000L,2023L);
		movies.forEach(System.err::println);
		
	}
	
//	@Test
	public void testfindByYearAndGenre() {
		List<Movie> movies = this.movieDao.findByYearAndGenre(1988L,"Sci_fi");

		
		for(Movie movie : movies) {
			log.info("Movie "+movie);
		}
	}
	
//	@Test
	public void testfindByYearOrGenre() {
		List<Movie> movies = this.movieDao.findByYearOrGenre(1988L,"Sci_fi");
		movies.forEach(System.err::println);
		
	}
	
//	@Test
	public void testfindByGenreOrderByYear() {
		List<Movie> movies = this.movieDao.findByGenreOrderByYear("Sci_fi");
		movies.forEach(System.err::println);
		
	}
	
//	@Test
	public void testfindByGenreOrderByYearDesc() {
		List<Movie> movies = this.movieDao.findByGenreOrderByYearDesc("Sci_fi");
		movies.forEach(System.err::println);
		
	}
	
//	@Test
	public void testfindByTitleContains() {
		List<Movie> movies = this.movieDao.findByTitleContains("oy");
		movies.forEach(System.err::println);
		
	}
	
//	@Test
	public void testfindByTitleLike() {
		List<Movie> movies = this.movieDao.findByTitleLike("sa%");
		movies.forEach(System.err::println);
		
	}
	
//	@Test
	public void testfindByTitleIgnoreCase() {
		List<Movie> movies = this.movieDao.findByTitleIgnoreCase("forrest Gump");
		movies.forEach(System.err::println);
		
	}
	
	
//	@Test
	public void testfindByTitleAndGenreAllIgnoreCase() {
		List<Movie> movies = this.movieDao.findByTitleAndGenreAllIgnoreCase("forrest Gump","drama");
		movies.forEach(System.err::println);
		
	}
	
//	@Test
	public void testfindDistinctMovieByGenre() {
		List<Movie> movies = this.movieDao.findDistinctMovieByGenre("drama");
		movies.forEach(System.err::println);
		
	}
	
//	@Test
	public void testcountByGenre() {
		Long movies = this.movieDao.countByGenre("sci_fi");
		System.err.println("Count " + movies);
		Long allcount = this.movieDao.count();
		System.err.println("Total Count " + allcount);	
	}
	
//	@Test
	public void testexistByGenre() {
		boolean exist = this.movieDao.existsMovieByGenre("sci_fi");
		System.err.println("Is Exist " + exist);
	}
	
//	@Test 
	@Transactional
	public void testdeleteByGenre() {
		long deleteCount = this.movieDao.deleteByGenre("horror");
		System.err.println("Delete Count  " + deleteCount);
	}
	
//	@Test 
	public void testfindMovieByYear() {
		List<Movie> movies = this.movieDao.findMovieByYear(2010L);
		System.err.println("Movies  " + movies);
	}
	
	@Test 
	public void testfindMovieByYearNative() {
		List<Movie> movies = this.movieDao.findMovieByYearNative(2010L);
		System.err.println("Movies Native  " + movies);
	}
}
