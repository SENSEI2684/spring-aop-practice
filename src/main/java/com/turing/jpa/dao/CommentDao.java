package com.turing.jpa.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.turing.jpa.dto.MovieidCommentCount;
import com.turing.jpa.model.entity.Comment;
import com.turing.jpa.model.entity.Movie;

@Repository
public interface CommentDao extends JpaRepository<Comment, Long>{

	@Query("select cm.movie.id,count(*) from Comment cm group by cm.movie.id")
	List<MovieidCommentCount> getNoOfCommentsByMovieId();
	
	@Query("select cm.movie.id,count(*) from Comment cm group by cm.movie.id having count(*) > ?1")
	List<MovieidCommentCount> getNoOfCommentsByMovieIdHavingCountGreaterThan(int count);
}
