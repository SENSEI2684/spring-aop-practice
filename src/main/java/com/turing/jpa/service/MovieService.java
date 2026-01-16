package com.turing.jpa.service;

import java.util.List;

import com.turing.jpa.controller.rest.exception.NotFoundException;
import com.turing.jpa.dto.ActorDto;
import com.turing.jpa.dto.MovieDto;

public interface MovieService {
	
	List<MovieDto> getAllMovie();
	MovieDto getMovieById(Long movieId) throws NotFoundException;
	MovieDto saveMovie(MovieDto movieDto);
	MovieDto updateMovie(MovieDto movieDto) throws NotFoundException;
	MovieDto deleteMovieById(Long movieId) throws NotFoundException;
	List<ActorDto> getActorsInMovie(Long movieId) throws NotFoundException;
	ActorDto assignActorToMovie(Long movieId,Long actorId) throws NotFoundException;
}
