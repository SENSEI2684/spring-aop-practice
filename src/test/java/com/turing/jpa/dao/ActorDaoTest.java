package com.turing.jpa.dao;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.turing.jpa.model.entity.Actor;
import com.turing.jpa.model.entity.Gender;
import com.turing.jpa.model.entity.Name;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
public class ActorDaoTest {

	@Autowired
	ActorDao actorDao;
	
	@Test
	public void testInsertActor() {
		Actor actor = new Actor();
		
		Name name = new Name();		
		name.setFirstName("FirstName");
		name.setLastName("LastName");
		actor .setName(name);
		
		actor.setGender(Gender.Female);
		Date birthdate = new GregorianCalendar(1975,5,10).getTime();
		actor.setBirthday(birthdate);
		this.actorDao.save(actor);
		
		assertNotNull(actor.getId());
		log.info("Actor " + actor);
	}
	@Test
	public void updateBirthdate() {
		Optional<Actor> actorResult = this.actorDao.findById(1L);
		Actor actor = actorResult.get();
		Date birthdate = new GregorianCalendar(1974,11,10).getTime();
		actor.setBirthday(birthdate);
		
		this.actorDao.save(actor);
	}
	
	//@Test
	public void deleteActor() {
		Optional<Actor> actorResult = this.actorDao.findById(2L);
		Actor actor = actorResult.get();
		this.actorDao.delete(actor);
	}
	
	/*
	@Test
	public void testFormulaFullName() {
		Optional<Actor> actor = this.actorDao.findById(3L);
		log.info("Actor Fullname " + actor.get().getFullName() );
		assertEquals("Kate Winslet", actor.get().getFullName());
	}
	*/
	
	@Test
	public void testFormulaAge() {
		Optional<Actor> actor = this.actorDao.findById(3L);
		log.info("Actor age " + actor.get().getAge());
		assertEquals(50, actor.get().getAge());
	}
}
