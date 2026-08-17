package com.dcl.ams.actoreserviceimpl;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dcl.ams.exceptions.ActorsNotFoundByIdException;
import com.dcl.ams.exceptions.ActorsNotFoundByIndustryException;
import com.dcl.ams.exceptions.ActorsNotFoundByNameException;
import com.dcl.ams.exceptions.ActorsNotFoundByNationalityException;
import com.dcl.ams.exceptions.ActorsNotFoundException;
import com.dcl.ams.model.Actor;
import com.dcl.ams.repository.ActorRepository;
import com.dcl.ams.service.ActorService;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Service
@AllArgsConstructor
@Getter
@Setter
public class ActorServiceImpl implements ActorService{
	
	private final ActorRepository repository;
	//SAVE ACTOR
	@Override
	public Actor addActor(Actor actor) {
		return repository.save(actor);
	}
	//FETCH ALL ACTORS
	@Override
	public List<Actor> findAllActors() {
		
		List<Actor> existingActor= repository.findAll();
		if(existingActor.isEmpty()) {
		throw new ActorsNotFoundException("ACTORS NOT FOUND :( ");
		}else {
			return existingActor;
		}
	}
	@Override
	public Actor findActorsbyID(int actorID) {
		Optional<Actor> optional=repository.findById(actorID);
		if(optional.isEmpty()) {
		throw new ActorsNotFoundByIdException("ACTORS NOT FOUND :( ");
		}else {
			Actor existingActor=optional.get();
			return existingActor;
		}
	}
	@Override
	public Actor updateActor(int actorID, Actor updatedActor) {
		Optional<Actor> optional=repository.findById(actorID);
		if(optional.isEmpty()) {
			throw new ActorsNotFoundByIdException("ACTORS NOT FOUND :( ");
		}else {
			Actor existingActor =optional.get();
			updatedActor.setId(existingActor.getId());
			return repository.save(updatedActor);
		}
	}
	@Override
	public Actor deletedActorByID(int actorID) {
		Optional<Actor> optional=repository.findById(actorID);
		if(optional.isEmpty()) {
			throw new ActorsNotFoundByIdException("ACTORS NOT FOUND :( ");
		}else {
			Actor existingActor =optional.get();
					repository.delete(existingActor);
					return existingActor;
		}
	}
	@Override
	public List<Actor> fetchingActorbyName(String actorName) {
		List<Actor> actors= repository.findByName(actorName);
		if(actors.isEmpty()) {
			throw new ActorsNotFoundByNameException("ACTORS NOT FOUND :( ");
		}else {
			return actors;
		}
	}
	@Override
	public List<Actor> fetchingActorbyIndustry(String industry) {
		List<Actor> actors=repository.findByIndustry(industry);
		if(actors.isEmpty()) {
			throw new ActorsNotFoundByIndustryException("ACTORS NOT FOUND :( ");
		}else {
			return actors;
		}
	}
	@Override
	public List<Actor> fetchingActorbyNationality(String nationality) {
		List<Actor> actors=repository.findByNationality(nationality);
		if(actors.isEmpty()) {
			throw new ActorsNotFoundByNationalityException("ACTORS NOT FOUND :( ");
		}
		else {
			return actors;
		}
	}
	@Override
	public List<Actor> findActorBetweenAge(int age1, int age2) {
		return repository.findByAgeBetween(age1,age2);
	}
	
	@Override
	public boolean findActorExistsByName(String name) {
		boolean actors=repository.existsByName(name);
		if(actors==false) {
			return false;
		}else {
		return actors;}
	} 
	
}