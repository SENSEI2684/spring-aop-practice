package com.turing.jpa.dao;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.turing.jpa.model.entity.Comment;
import com.turing.jpa.model.entity.Movie;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@Rollback(false)
public class CommentTest {
	
	@Autowired
	MovieRepository movieDao;
	
//	@Test
	@Transactional
	public void testinsertComment() {
		Optional<Movie> moviresult = this.movieDao.findById(4L);
		Movie movie = moviresult.get();
		
		Comment c1 = new Comment();
		c1.setComment("comment1 for Toy Story");
		c1.setMovie(movie);
		movie.getComment().add(c1);
		
		Comment c2 = new Comment();
		c2.setComment("comment2 for Toy Story");
		c2.setMovie(movie);
		movie.getComment().add(c2);
		
		this.movieDao.save(movie);
	}
	
//	@Test
	@Transactional
	public void testInsertNewMovie() {
		Movie movie = new Movie();
		movie.setTitle("Toy Story");
		
		Comment c1 = new Comment();
		c1.setComment("comment1 for Movie 7");
		c1.setMovie(movie);
		movie.getComment().add(c1);
		
		Comment c2 = new Comment();
		c2.setComment("comment2 for movie 7");
		c2.setMovie(movie);
		movie.getComment().add(c2);
		
		this.movieDao.save(movie);
	}
	
//	@Test
	@Transactional
	public void testUpdateComment() {
		Optional<Movie> moviresult = this.movieDao.findById(5L);
		Movie movie = moviresult.get();
		
		List<Comment> comments = movie.getComment();
		
//		for (Comment comment : movie.getComment()) {
//	        if (comment.getId().equals(10L)) {
//	            comment.setComment("BuzzLight Year Cool");
//	        }
//		}// find with exact id number from iteration 
		
		Comment comment = 	comments.get(1);// find with direct index no
		comment.setComment("Woody and bestlight year best firend");
		
		this.movieDao.save(movie);
	}
	
//	@Test
	@Transactional
	public void testCommentDelete() {
		Optional<Movie> moviresult = this.movieDao.findById(5L);
		Movie movie = moviresult.get();
		List<Comment> comments = movie.getComment();
		comments.remove(0);
//		movie.setComment(comments);
		this.movieDao.save(movie);
	}
	
//	@Test
	@Transactional
	public void testMovieDelete() {
		Optional<Movie> moviresult = this.movieDao.findById(4L);
		Movie movie = moviresult.get();
		this.movieDao.delete(movie);
	}
	
	
	@Test
	@Transactional
	public void testFetchMovie() {
		List<Movie> movies = this.movieDao.findAll();
		for(Movie movie : movies) {
			System.err.println("Movie " + movie);
			System.err.println("Comment size for  " + movie.getId() + " size " + movie.getComment().size());
		}
	}
	
//	@Test
	@Transactional
	public void testFindbyId() {
		Optional<Movie> moviresult = this.movieDao.findById(1L);
		Movie movie = moviresult.get();
		System.err.println("Movie Comment " + movie.getComment());
	}
}
