package com.dcl.ams.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.dcl.ams.model.Actor;


public interface ActorRepository extends JpaRepository<Actor,Integer>{

	//JpaRepository gives extra fetures 
//public interface ActorRepository extends CrudRepository<Actor,Integer> only for crud operstions
	//save(Actor a)
	//findById(int actorId)
	//findAll()
	//delete(Actor a)
	//deleteById(int actorId)
	
	/* JPQL Query */
	@Query("select a from Actor a where a.name = ?1")
	List<Actor> fetchMeActorByName(String name);
	
	/* SQL Query */
	@Query(value = "select * from actors where industry = ?1", nativeQuery = true)
	List<Actor> fetchMeActorByIndustry(String industry);

	List<Actor> findByName(String actorName); 
	
	List<Actor> findByNationality(String nationality);

	List<Actor> findByIndustry(String industry);
	
	List<Actor> findByAgeGreaterThan(int age);
	
List<Actor> findByAgeLessThan(int age);
	
	List<Actor> findByAgeGreaterThanEqual(int age);
	
	List<Actor> findByAgeLessThanEqual(int age);

	List<Actor> findByAgeBetween(int age1, int age2);
	
List<Actor> findByIndustryAndNationality(String industry, String nationality);
	
	List<Actor> findByNameStartingWith(String prefix);
	
	List<Actor> findByNameEndingWith(String suffix);
	
	List<Actor> findByNameContaining(String value);
	
	List<Actor> findByAgeOrderByNameAsc(int age);
	
	List<Actor> findByAgeOrderByNameDesc(int age);

	/* ----------------------------------------------------------------------------------------------------------- */
	
	boolean existsByName(String name);
	
	boolean existsByIndustry(String industry);
	
	boolean existsByNationality(String nationality);
	//----------------------------------------------------------------------------------------------
	/* deleteBy */
	void deleteByName(String name);
	
	long deleteByIndustry(String industry);
	
	long deleteByAgeLessThan(int age);

}
