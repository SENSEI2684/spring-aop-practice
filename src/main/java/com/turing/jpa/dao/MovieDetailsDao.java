package com.turing.jpa.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.turing.jpa.model.entity.Book;
import com.turing.jpa.model.entity.MovieDetails;

@Repository
public interface MovieDetailsDao extends JpaRepository<MovieDetails, Long>{

}
