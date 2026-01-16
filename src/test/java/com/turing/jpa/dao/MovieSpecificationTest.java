package com.turing.jpa.dao;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.test.annotation.Rollback;

import com.turing.jpa.dao.specification.MovieSpecification;
import com.turing.jpa.model.entity.Movie;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@Rollback(false)
public class MovieSpecificationTest {
	
	@Autowired
	MovieRepository movieDao;
	
//	@Test
	public void testMovieInYear()
	{
		Specification<Movie> spec = MovieSpecification.getMovieByTitleOrYearNormalQuery("One Piece",1999L);
		List<Movie> movies = this.movieDao.findAll(spec);
		movies.forEach(System.out::println);
	}
	
//	@Test
	public void testGetMovieByTitleOrYear()
	{
		Specification<Movie> spec = MovieSpecification.getMovieByTitleOrYear(null, 1999L); 
		List<Movie> movies = this.movieDao.findAll(spec);
		movies.forEach(System.out::println);
	}
	
//	@Test
	public void testGetMovieByTitleOrYearVersion2()
	{	
		Specification<Movie> spec1 = MovieSpecification.getAllMovieInYear(null);
		Specification<Movie> spec2 = MovieSpecification.getAllMovieByTitle("One Piece");
		Specification<Movie> spec = spec1.or(spec2);
		List<Movie> movies = this.movieDao.findAll(spec);
		movies.forEach(System.out::println);
	}
	
//	@Test
	public void testGetMovieWithActorName()
	{
		Specification<Movie> spec = MovieSpecification.getMovieWithActorName("Movie0",null); 
		List<Movie> movies = this.movieDao.findAll(spec);
		movies.forEach(System.out::println);
	}
	
//	@Test
	public void testGetMovieWithOrderBy()
	{
		Specification<Movie> spec = MovieSpecification.getMovieWithOrderBy(); 
		List<Movie> movies = this.movieDao.findAll(spec);
		movies.forEach(System.out::println);
	}
	
	@Test
	public void testGetMovieInGenere()
	{   
		List<String> genre = new ArrayList<>();
		genre.add("Drama");
		Specification<Movie> spec = MovieSpecification.getMovieInGenere(genre); 
		List<Movie> movies = this.movieDao.findAll(spec);
		movies.forEach(System.out::println);
	}
}
