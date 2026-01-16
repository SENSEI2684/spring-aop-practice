package com.turing.jpa.rest;


import static org.hamcrest.CoreMatchers.containsString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.turing.jpa.controller.rest.api.impl.MovieApiController;
import com.turing.jpa.dto.MovieDetailsDto;
import com.turing.jpa.dto.MovieDto;
import com.turing.jpa.service.MovieService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
//@WebMvcTest(MovieApiController.class)
public class MovieApiTest {
	/*
	@Autowired	
	private MovieApiController controller;
	
//	@Autowired
//	private TestRestTemplate restTemplate;
	
	@Test
	void contextLoads() throws Exception {
		assertThat(controller).isNotNull();
	}
	*/
	
	@Autowired
	private MockMvc mockMvc;
	
	@MockitoBean
	MovieService movieService;
	
	@Test
	void getAllMovieShouldReturnMovies() throws Exception {
		List<MovieDto> dtos = new ArrayList<MovieDto>();
		
		MovieDto movie1 = new MovieDto();
		movie1.setId(1L);
		movie1.setGenre("Shonen");
		movie1.setTitle("One Piece");
		movie1.setYear(1998L);
		MovieDetailsDto details1 = new MovieDetailsDto();
		details1.setDetails("A autism captain and his volunteer crew save the world");
		movie1.setMovieDetails(details1);
		
		dtos.add(movie1);
		
		MovieDto movie2 = new MovieDto();
		movie2.setId(1L);
		movie2.setGenre("Shonen");
		movie2.setTitle("Naruto");
		movie2.setYear(2000L);
		MovieDetailsDto details2 = new MovieDetailsDto();
		details2.setDetails("A trouble maker foxy boy and his journey to hokage");
		movie2.setMovieDetails(details2);
		
		dtos.add(movie2);
		
		MovieDto movie3 = new MovieDto();
		movie3.setId(1L);
		movie3.setGenre("Shonen");
		movie3.setTitle("JoJo");
		movie3.setYear(2012L);
		MovieDetailsDto details3 = new MovieDetailsDto();
		details3.setDetails("A real handsome muscular wealthy family and his ever lose villains series");
		movie3.setMovieDetails(details3);
		
		dtos.add(movie3);
		
		when(movieService.getAllMovie()).thenReturn(dtos);
	// this above data are fake data for to only test API not integration test
		
		this.mockMvc.perform(get("/api/movies"))// when calling /api/movies
					.andDo(print())
					.andExpect(status().isOk())//status must be OK
					.andExpect(content().string(containsString("One Piece")));
				
	}
}
