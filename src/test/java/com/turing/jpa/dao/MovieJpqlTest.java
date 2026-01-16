package com.turing.jpa.dao;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.turing.jpa.dao.querymethod.MoviePaginationTest;
import com.turing.jpa.dto.MovieandActorName;
import com.turing.jpa.dto.MovieidCommentCount;
import com.turing.jpa.dto.TitleAndGenre;
import com.turing.jpa.dto.TitleGenre;

import com.turing.jpa.model.entity.Movie;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@Rollback(false)
public class MovieJpqlTest {
	
	@Autowired
	MovieRepository movieDao;
	@Autowired
	CommentDao commentDao;
	
//	@Test
	public void testGetAll() {
		List<Movie> movie = this.movieDao.findAllMovie();
		movie.forEach(System.err::println);
	}
	
//	@Test
	public void testGetAllMovieWithGenre() {
		List<Movie> movie = this.movieDao.findAllMovieWithGenre("horror");
		movie.forEach(System.err::println);
	}
	
//	@Test
	public void testfindMovieCountWithGenre() {
		long count = this.movieDao.findMovieCountWithGenre("horror");
		System.err.println(count);
	}
	
//	@Test
	public void testFindAllMovieWithTitleAndGenreWithInterfaceProjection() {
		List<TitleAndGenre > movie = this.movieDao.findAllMovieWithTitleAndGenreWithInterfaceProjection();
		for(TitleAndGenre ok : movie) {
			log.info("Title " + ok.getTitle() + " Genere " + ok.getGenre());
		}
	}
	
//	@Test
	public void testFindAllMovieWithTitleAndGenreWithRecordProjection() {
		List<TitleGenre > movie = this.movieDao.findAllMovieWithTitleAndGenreWithRecordProjection();
		for(TitleGenre ok : movie) {
			log.info("Title " + ok.title() + " Genere " + ok.genre());
		}
	}
	
//	@Test
	public void TestfFindAllMovieWithYearLessThan() {
		List<Movie> movie = this.movieDao.findAllMovieWithYearLessThan(2006L);
		movie.forEach(System.err::println);
	}
	
//	@Test
	public void TestFindMovieWithActorFullName() {
		List<Movie> movie = this.movieDao.findMovieWithActorFullName("Leonardo DiCaprio");
		movie.forEach(System.err::println);
	}
	
//	@Test
	public void TestFindMovieWithActorLeftJoin() {
		List<MovieandActorName> movie = this.movieDao.findMovieWithActorIdLeftJoin(1L);
		for(MovieandActorName ok : movie) {
			log.info(ok.getMovie() + " Actor Name " + ok.getfullName());
		}
	}
	
//	@Test
	public void TestFindMovieWithOrderByYear() {
		List<Movie> movie = this.movieDao.findMovieWithOrderByYear();
		movie.forEach(System.err::println);
	}
	
//	@Test
	public void TestGetNoOfCommentsByMovieId() {
		List<MovieidCommentCount> movie = this.commentDao.getNoOfCommentsByMovieId();
		movie.forEach(System.err::println);
	}
	
//	@Test
	public void TestGetNoOfCommentsByMovieIdHavingCountGreaterThan() {
		List<MovieidCommentCount> movie = this.commentDao.getNoOfCommentsByMovieIdHavingCountGreaterThan(2);
		movie.forEach(System.err::println);
	}
	
//	@Test
	public void TestUdateMovieGenreById() {
		int movie = this.movieDao.updateMovieGenreById(2L,"Drama");
		System.err.println("Movie Update " + movie);
	}
	
//	@Test
	public void TestdeleteMovieById() {
		int movie = this.movieDao.deleteMovieById(21L);
		System.err.println("Movie Delete	 " + movie);
	}
	
	@Test
	public void TestinsertTwoMovie() {
		int movie = this.movieDao.insertTwoMovieNamepara("Naruto","One Piece");
		System.err.println("Movie Insert	 " + movie);
	}
		
}
