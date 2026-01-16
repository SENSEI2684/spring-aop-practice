package com.turing.jpa.dao;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.querydsl.core.Tuple;
import com.turing.jpa.dto.CountAndGenre;
import com.turing.jpa.model.entity.Movie;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@Rollback(false)
public class MovieQueryDslTest {

	@Autowired
	MovieDao movieDao;

//	@Test
	public void testMovieByYear() {
		List<Movie> movies = this.movieDao.findByYear(2000L);
		movies.forEach(System.out::println);
	}
//	Hibernate: select m1_0.id,m1_0.created_at,m1_0.genre,m1_0.title,m1_0.updated_at,m1_0.year from movie m1_0 where m1_0.year>=?

//	@Test
	public void testGetFirstMovieByGenre() {
		Movie movie = this.movieDao.getFirstMovieByGenre("horror");
		log.info("Movie is " + movie);
	}
//	Hibernate: select m1_0.id,m1_0.created_at,m1_0.genre,m1_0.title,m1_0.updated_at,m1_0.year from movie m1_0 where m1_0.genre=? limit ?
//	Hibernate: select m1_0.id,m1_0.created_at,m1_0.genre,m1_0.title,m1_0.updated_at,m1_0.year from movie m1_0 where m1_0.genre=?

	@Test
	public void testFindByYearAndGenre() {
		List<Movie> movies = this.movieDao.findByYearAndGenre(null,"drama");
		movies.forEach(System.out::println);
	}
//	Hibernate: select m1_0.id,m1_0.created_at,m1_0.genre,m1_0.title,m1_0.updated_at,m1_0.year from movie m1_0 where m1_0.year=? and m1_0.genre=?
//	Hibernate: select m1_0.id,m1_0.created_at,m1_0.genre,m1_0.title,m1_0.updated_at,m1_0.year from movie m1_0 where m1_0.genre=?
	
//	@Test
	public void testGetMovieByActor() {
		List<Movie> movies = this.movieDao.getMovieByActor("Leonardo");
		movies.forEach(System.out::println);
	}
//	Hibernate: select m1_0.id,m1_0.created_at,m1_0.genre,m1_0.title,m1_0.updated_at,m1_0.year 
//	from movie m1_0 join actor_in_movie a1_0 on m1_0.id=a1_0.movie_id join actor a1_1 on a1_1.id=a1_0.actor_id where CONCAT(a1_1.first_name," ",a1_1.last_name) like ? escape '!'

//	@Test
	public void testGetMovieByActorOrderBy() {
		List<Movie> movies = this.movieDao.getMovieByActorOrderBy("Leonardo");
		movies.forEach(System.out::println);
	}
	
//	@Test
	public void testFindMovieGroupByGenre() {
		List<CountAndGenre> movies = this.movieDao.findMovieGroupByGenre("Drama");
		movies.forEach(System.out::println);
	}
	
//	@Test
	public void testGetAllMovieWithIdName() {
		List<Tuple> movies = this.movieDao.getAllMovieWithIdName();
		movies.forEach(System.out::println);
		for(Tuple tuple : movies) {
			log.info("ID " + tuple.get(0,Long.class )+ " Name " + tuple.get(1,String.class));
		}
	}
	
//	@Test
	public void testGetMovieByGenreSubQuery(String genre) {
		List<Movie> movies  = this.movieDao.getMovieByGenreSubQuery("drama");
		movies.forEach(System.out::println);
	}
	
	@Test
	public void testGetMovieByDynamicTitleList() {
		List<String> title = new ArrayList<String>();
		title.add("movie1");
		title.add("Movie0");
		title.add("Naruto");
		List<Movie> movies  = this.movieDao.getMovieByDynamicTitle(title);
		movies.forEach(System.out::println);
	}
}
