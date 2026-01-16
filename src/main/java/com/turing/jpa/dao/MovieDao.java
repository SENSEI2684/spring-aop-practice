package com.turing.jpa.dao;

import java.util.List;

import org.springframework.data.querydsl.QuerydslPredicateExecutor;

import com.querydsl.core.Tuple;
import com.turing.jpa.dto.CountAndGenre;
import com.turing.jpa.model.entity.Movie;

public interface MovieDao {
	
	List<Movie> findByYear(Long year);
	List<Movie> findByYearAndGenre(Long year,String genre);
	Movie getFirstMovieByGenre(String genre);
	List<Movie> findByYearOrGenre(Long year, String genre);
	List<Movie> getMovieByActor(String fullName);
	List<Movie> getMovieByActorOrderBy(String fullName);
	List<CountAndGenre> findMovieGroupByGenre(String genre);
	List<Tuple> getAllMovieWithIdName();
	List<Movie> getMovieByGenreSubQuery(String genre);
	List<Movie> getMovieByDynamicTitle(List<String>title);
}
