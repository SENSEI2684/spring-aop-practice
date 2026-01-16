 package com.turing.jpa.dao.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.Tuple;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.JPAExpressions;
import com.querydsl.jpa.JPQLTemplates;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.turing.jpa.dao.MovieDao;
import com.turing.jpa.dto.CountAndGenre;
import com.turing.jpa.model.entity.Movie;
import com.turing.jpa.model.entity.QActor;
import com.turing.jpa.model.entity.QMovie;

import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Repository
public class MovieDaoImpl implements MovieDao {

	@PersistenceContext
	private EntityManager em;
/*
	private JPAQueryFactory queryFactory;

	@PostConstruct
	public void init() {
		this.queryFactory = new JPAQueryFactory(JPQLTemplates.DEFAULT, em);
	}
*/
	@Override
	public List<Movie> findByYear(Long year) {
		final JPAQuery<Movie> query = new JPAQuery<>(em);
		final QMovie movie = QMovie.movie;

		return query.from(movie).where(movie.year.goe(year)).fetch();

	}
	
	@Override
	public Movie getFirstMovieByGenre(String genre) {
		final JPAQuery<Movie> query = new JPAQuery<>(em);
		final QMovie movie = QMovie.movie;

		return query
				.from(movie)
				.where(movie.genre.eq(genre))
				.fetchFirst();
	}

	@Override
	public List<Movie> findByYearAndGenre(Long year, String genre) {
		final JPAQuery<Movie> query = new JPAQuery<>(em);
		final QMovie movie = QMovie.movie;
		List<Predicate> predicate = new ArrayList<Predicate>();
		
		if(year != null) {
			predicate.add(movie.year.eq(year));
		}
		if(genre != null) {
			predicate.add(movie.genre.eq(genre));
		}
		Predicate[] pre = predicate.toArray(new Predicate[] {});
		return query
				.from(movie)
				.where(pre)
				.fetch();
	}

	@Override
	public List<Movie> findByYearOrGenre(Long year, String genre) {
	    final JPAQuery<Movie> query = new JPAQuery<>(em);
	    final QMovie movie = QMovie.movie;

	    BooleanExpression combined = null; // will hold the OR condition

	    if (year != null) {
	        combined = movie.year.eq(year); // first condition
	    }
	    if (genre != null) {
	        BooleanExpression genreCond = movie.genre.eq(genre);
	        if (combined != null) {
	            combined = combined.or(genreCond); // combine with OR
	        } else {
	            combined = genreCond; // only genre condition exists
	        }
	    }

	    // if no condition provided, return all movies
	    if (combined != null) {
	        return query.from(movie)
	                    .where(combined) // single OR predicate
	                    .fetch();
	    } else {
	        return query.from(movie)
	                    .fetch(); // no where clause
	    }
	}
	
	@Override
	public List<Movie> getMovieByActor(String fullName){
		final JPAQuery<Movie> query = new JPAQuery<>(em);
		final QMovie movie = QMovie.movie;
		final QActor actor = QActor.actor;
		List<Predicate> predicate = new ArrayList<Predicate>();
		return query
				.from(movie)
				.innerJoin(movie.actors,actor)
				.where(actor.name.fullName.contains(fullName))
				.fetch();
	}
	@Override
	public List<Movie> getMovieByActorOrderBy(String fullName){
		final JPAQuery<Movie> query = new JPAQuery<>(em);
		final QMovie movie = QMovie.movie;
		final QActor actor = QActor.actor;
		List<Predicate> predicate = new ArrayList<Predicate>();
		return query
				.from(movie)
				.innerJoin(movie.actors,actor)
				.where(actor.name.fullName.contains(fullName))
				.orderBy(movie.title.desc())
				.fetch();
	}

	@Override
	public List<CountAndGenre> findMovieGroupByGenre(String genre) {
		final JPAQuery<Movie> query = new JPAQuery<>(em);
		final QMovie movie = QMovie.movie;

		return query
				.select(Projections.constructor(CountAndGenre.class, movie.count(),movie.genre))
				.from(movie)
				.groupBy(movie.genre)
				.fetch();
	}

	@Override
	public List<Tuple> getAllMovieWithIdName() {
		final JPAQuery<Movie> query = new JPAQuery<>(em);
		final QMovie movie = QMovie.movie;

		return query
				.select(movie.id,movie.title)
				.from(movie)
				.fetch();
	}

	@Override
	public List<Movie> getMovieByGenreSubQuery(String genre) {
		final JPAQuery<Movie> query = new JPAQuery<>(em);
		final QMovie movie = QMovie.movie;
		
		return query
				.from(movie)
				.where(movie.id.in(
						JPAExpressions.select(movie.id)
						.from(movie)
						.where(movie.genre.eq(genre))
						))
				.fetch();
//actually this code is not make scene we dont have actor_in_movie entity so this is for subquery eg
	}
	
	@Override
	public List<Movie> getMovieByDynamicTitle(List<String>title){
		final JPAQuery<Movie> query = new JPAQuery<>(em);
		final QMovie movie = QMovie.movie;
		BooleanBuilder builder = new BooleanBuilder();
		
		for(String titles : title) {
//			builder.or(movie.title.contains(titles));
			builder.or(movie.title.eq(titles));
		}
		
		return query
				.from(movie)
				.where(builder)
				.fetch();
	}
}


