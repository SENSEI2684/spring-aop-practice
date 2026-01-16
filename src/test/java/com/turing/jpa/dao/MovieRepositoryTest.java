package com.turing.jpa.dao;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.awt.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.turing.jpa.model.entity.Movie;
import com.turing.jpa.model.entity.MovieDetails;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
public class MovieRepositoryTest {
	
	@Autowired
	MovieRepository movieDao;
	
	@Autowired
	MovieDetailsDao movieDetailDao;
	
	@Test
	public void testInsertMovie() {
		for(int i = 0 ; i <=20 ; i ++) {
			Movie movie = new Movie();
			movie.setTitle("Movie"+i );
			movie.setGenre("Horror");
			movie.setYear(2000L);
			
			MovieDetails movieDetail = new MovieDetails();
			movieDetail.setDetails("Movie" + i +" detail");
			movie.setMovieDetails(movieDetail);
			movieDetail.setMovie(movie);// in here it doesn't matter who write first movie.set or movieDetail.set
			this.movieDao.save(movie);
		}
		
		
		
		
//		this.movieDetailDao.save(movieDetail);
		
		
//		assertNotNull(movie.getId());
		
//		Movie savedMovie = this.movieDao.getById(movie.getId());
		// Returns a proxy object
		// Throws exception if ID does not exist
//		Optional<Movie> savedMovie = this.movieDao.findById(movie.getId());
		// Executes SQL immediately
		// Returns Optional.empty() if ID does not exist
//		assertEquals("Titanic", savedMovie.get().getTitle());
//		
//		log.info("movie " + movie);
//		log.info("saved movie " + savedMovie);
	}
	
//	@Test
	public void testselectid() {
		Optional<Movie> movieResult = this.movieDao.findById(2L);
		Movie movie = movieResult.get();
		
//		log.info("Movie " + movie);
//		log.info("movie detail " + movie.getMovieDetail());
		System.err.println("Movie " + movie);
	}
	
//	@Test
	public void testselectAll() {
		java.util.List<Movie> movie = this.movieDao.findAll();
		for(Movie mo : movie)	 {
			log.info("Movie " + mo);
			log.info("movie detail " + mo.getMovieDetails());
		}
	}
	
//	@Test
	public void testUpdate() {
		Optional<Movie> movieResult = this.movieDao.findById(2L);
		Movie movie = movieResult.get();
		movie.getMovieDetails().setDetails("Update MOvie dateail for id 2");
		this.movieDao.save(movie);
		
	}
	
//	@Test
	public void testDelete() {
		java.util.List<Movie> movie = this.movieDao.findAll();
//		
//		for (Movie movie : movieResult) {
//	        if (movie.getId() == 8 && movie.getId() <= 6) {
//	            this.movieDao.delete(movie);
//	        }
//	    }
//		Movie movie = movieResult.get();
		movieDao.deleteAll(movie);
	}
}
