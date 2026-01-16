package com.turing.jpa.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.turing.jpa.model.entity.Actor;
import com.turing.jpa.model.entity.Book;

@Repository
public interface ActorDao extends JpaRepository<Actor,Long>{

	
}
