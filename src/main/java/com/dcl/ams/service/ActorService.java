package com.dcl.ams.service;


import java.util.List;

import com.dcl.ams.model.Actor;

public interface ActorService {

	Actor addActor(Actor actor);

	List<Actor> findAllActors();

	Actor findActorsbyID(int actorID);

	Actor updateActor(int actorID, Actor updatedActor);

	Actor deletedActorByID(int actorID);

	List<Actor> fetchingActorbyName(String actorName);

	List<Actor> fetchingActorbyIndustry(String industry);

	List<Actor> fetchingActorbyNationality(String nationality);

	List<Actor> findActorBetweenAge(int age1, int age2);

	boolean findActorExistsByName(String name);


}
