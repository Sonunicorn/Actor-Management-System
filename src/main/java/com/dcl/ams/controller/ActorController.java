package com.dcl.ams.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.dcl.ams.model.Actor;
import com.dcl.ams.service.ActorService;
import com.dcl.ams.util.ResponseStructure;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@RestController
@AllArgsConstructor
@Getter
@Setter

public class ActorController {

	private final ActorService service;

	// S A V E ---- A C T O R
	@PostMapping("/actors")
	public ResponseEntity<ResponseStructure<Actor>> createActor(@RequestBody Actor actor) {
		Actor savedActor = service.addActor(actor);
		ResponseStructure<Actor> rs = new ResponseStructure<Actor>();
		rs.setStatusCode(HttpStatus.CREATED.value());
		rs.setMessage("Actor object is created sucessfully");
		rs.setData(savedActor);
		return new ResponseEntity<ResponseStructure<Actor>>(rs, HttpStatus.CREATED);
	}

//--------------------------------------------------------------------------------------------------------------
// F I N D ---A L L
	@GetMapping(value = "/actors")
	public ResponseEntity<ResponseStructure<List<Actor>>> displayAllActors() {
		List<Actor> list = service.findAllActors();
		ResponseStructure<List<Actor>> rs = new ResponseStructure<List<Actor>>();
		rs.setStatusCode(HttpStatus.FOUND.value());
		rs.setMessage("Actor object is found sucessfully");
		rs.setData(list);

		return new ResponseEntity<ResponseStructure<List<Actor>>>(rs,HttpStatus.FOUND);
	}

// F I N D    B Y   I D 
	@GetMapping(value = "/actors/id/{id}")
	public ResponseEntity<ResponseStructure<Actor>> displayActorByID(@PathVariable("id") int actorID) {
		Actor actor = service.findActorsbyID(actorID);
		ResponseStructure<Actor> rs = new ResponseStructure<Actor>();
		rs.setStatusCode(HttpStatus.FOUND.value());
		rs.setMessage("Actor object is found sucessfully");
		rs.setData(actor);
		return new ResponseEntity<ResponseStructure<Actor>>(rs, HttpStatus.FOUND);
	}

//------------------------------------------------------------------------------------------------------------
// U P D A T E 
	@PutMapping(value = "/actors/id/{id}")
	public ResponseEntity<ResponseStructure<Actor>> updateActorbyID(@PathVariable("id") int actorID, @RequestBody Actor updatedActor) {
		Actor actor = service.updateActor(actorID, updatedActor);
		ResponseStructure<Actor> rs = new ResponseStructure<Actor>();
		rs.setStatusCode(HttpStatus.OK.value());
		rs.setMessage("Actor object is updated sucessfully");
		rs.setData(actor);
		return new ResponseEntity<ResponseStructure<Actor>>(rs, HttpStatus.OK);
	}

//------------------------------------------------------------------------------------------------------------
// D E L E T E
	@DeleteMapping(value = "/actors/id/{id}")
	public ResponseEntity<ResponseStructure<Actor>> deleteActorByID(@PathVariable("id") int actorID) {
		Actor actor = service.deletedActorByID(actorID);
		ResponseStructure<Actor> rs = new ResponseStructure<Actor>();
		rs.setStatusCode(HttpStatus.OK.value());
		rs.setMessage("Actor object is deleted sucessfully");
		rs.setData(actor);
		return new ResponseEntity<ResponseStructure<Actor>>(rs, HttpStatus.OK);
	}

//------------------------------------------------------------------------------------------------------------
// F E T C H -- B Y -- N A M E
	@GetMapping(value = "/actors/name/{name}")
	public ResponseEntity<ResponseStructure<List<Actor>>> fetchByName(@PathVariable("name") String actorName) {
		List<Actor> actors = service.fetchingActorbyName(actorName);
		ResponseStructure<List<Actor>> rs = new ResponseStructure<List<Actor>>();
		rs.setStatusCode(HttpStatus.FOUND.value());
		rs.setMessage("Actor object is found by name sucessfully");
		rs.setData(actors);
		return new ResponseEntity<ResponseStructure<List<Actor>>>(rs,HttpStatus.FOUND);

	}

//F E T C H -- B Y -- I N D U S T R Y
	@GetMapping(value = "/actors/industry/{industry}")
	public ResponseEntity<ResponseStructure<List<Actor>>> fetchByIndustry(@PathVariable String industry) {
		List<Actor> actors = service.fetchingActorbyIndustry(industry);
		ResponseStructure<List<Actor>> rs = new ResponseStructure<List<Actor>>();
		rs.setStatusCode(HttpStatus.FOUND.value());
		rs.setMessage("Actor object is found by industry sucessfully");
		rs.setData(actors);
		return new ResponseEntity<ResponseStructure<List<Actor>>>(rs,HttpStatus.FOUND);
	}

//F E T C H -- B Y -- N A T I O N A L I T Y
	@GetMapping(value = "/actors/nationality/{nationality}")
	public ResponseEntity<ResponseStructure<List<Actor>>> fetchByNationality(@PathVariable String nationality) {
		List<Actor> actors = service.fetchingActorbyNationality(nationality);
		ResponseStructure<List<Actor>> rs = new ResponseStructure<List<Actor>>();
		rs.setStatusCode(HttpStatus.FOUND.value());
		rs.setMessage("Actor object is found by nationality sucessfully");
		rs.setData(actors);
		return new ResponseEntity<ResponseStructure<List<Actor>>>(rs,HttpStatus.FOUND);
	}

//------------------------------------------------------------------------------------------------------------------
//F I N D ---A C T O R S ---BETWEEN ----A G E
	@GetMapping(value = "actors/ages/between/{age1}/{age2}")
	public ResponseEntity<ResponseStructure<List<Actor>>> fetchActorBetweenAge(@PathVariable int age1, @PathVariable int age2) {
		List<Actor> actor = service.findActorBetweenAge(age1, age2);
		ResponseStructure<List<Actor>> rs = new ResponseStructure<List<Actor>>();
		rs.setStatusCode(HttpStatus.FOUND.value());
		rs.setMessage("Actor object is found by between age is sucessfully");
		rs.setData(actor);
		return new ResponseEntity<ResponseStructure<List<Actor>>>(rs,HttpStatus.FOUND);
	}

// FIND ACTOR IF EXISTS BY NAME
	@GetMapping(value = "/find-actors-exists-by-name")
	public ResponseEntity<ResponseStructure<Boolean>> findActorIfExistsByName(String name) {
		boolean actorExists = service.findActorExistsByName(name);
		ResponseStructure<Boolean> rs=new ResponseStructure<Boolean>();
		rs.setStatusCode(HttpStatus.OK.value());
		rs.setMessage("Actor object is found by nationality sucessfully");
		rs.setData(actorExists);
		return new ResponseEntity<ResponseStructure<Boolean>>(rs,HttpStatus.OK);
	}
}
