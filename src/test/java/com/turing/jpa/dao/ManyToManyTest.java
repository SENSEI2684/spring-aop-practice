package com.turing.jpa.dao;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.turing.jpa.model.entity.Actor;
import com.turing.jpa.model.entity.Movie;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@Rollback(false)
public class ManyToManyTest {

	@Autowired
	MovieRepository movieDao;	
	
	@Autowired
	ActorDao actorDao;
	
	@Test
	@Transactional
	public void testSetActorToMovie() {
		Movie movie = this.movieDao.findById(1L).get();
		
		Actor leo = this.actorDao.findById(1L).get();
		Actor kate = this.actorDao.findById(3L).get();
		
		movie.getActors().add(leo);
		movie.getActors().add(kate);
		
//		leo.getMovies().add(movie);// this don't need to write in manytomany
//		kate.getMovies().add(movie);
		
		//this.movieDao.save(movie); // dont need to save manually because of @Transactional
	}
}
