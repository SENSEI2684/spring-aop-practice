package com.turing.jpa.service;

import java.util.List;

import com.turing.jpa.controller.rest.exception.NotFoundException;
import com.turing.jpa.dto.ActorDto;

public interface ActorService {
	List<ActorDto> getAllActors();
	ActorDto getActorById(Long actorId) throws NotFoundException;
	ActorDto saveActor(ActorDto actorDto);
	ActorDto updateActor(ActorDto actorDto)throws NotFoundException;
	ActorDto deleteActorById(Long actorId)throws NotFoundException;
}
