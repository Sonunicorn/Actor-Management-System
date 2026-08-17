package com.dcl.ams.exceptions.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.dcl.ams.exceptions.ActorsNotFoundByIdException;
import com.dcl.ams.exceptions.ActorsNotFoundByIndustryException;
import com.dcl.ams.exceptions.ActorsNotFoundByNameException;
import com.dcl.ams.exceptions.ActorsNotFoundByNationalityException;
import com.dcl.ams.exceptions.ActorsNotFoundException;
import com.dcl.ams.util.ErrorStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(ActorsNotFoundByIdException.class)
	public ResponseEntity<ErrorStructure<String>> handleActorNotFoundById(ActorsNotFoundByIdException exception){
		ErrorStructure<String> es=new ErrorStructure<String>();
		es.setErrorCode(HttpStatus.NOT_FOUND.value());
		es.setEroorMessage(exception.getMessage());
		es.setError("Actor with the requested id is not available in the database");
		return new ResponseEntity<ErrorStructure<String>>(es,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(ActorsNotFoundByIndustryException.class)
	public ResponseEntity<ErrorStructure<String>> handleActorNotFoundByIndustry(ActorsNotFoundByIndustryException exception){
		ErrorStructure<String> es=new ErrorStructure<String>();
		es.setErrorCode(HttpStatus.NOT_FOUND.value());
		es.setEroorMessage(exception.getMessage());
		es.setError("Actor with the requested Industry is not available in the database");
		return new ResponseEntity<ErrorStructure<String>>(es,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(ActorsNotFoundByNameException.class)
	public ResponseEntity<ErrorStructure<String>> handleActorNotFoundByName(ActorsNotFoundByNameException exception){
		ErrorStructure<String> es=new ErrorStructure<String>();
		es.setErrorCode(HttpStatus.NOT_FOUND.value());
		es.setEroorMessage(exception.getMessage());
		es.setError("Actor with the requested Name is not available in the database");
		return new ResponseEntity<ErrorStructure<String>>(es,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler
	public ResponseEntity<ErrorStructure<String>> handleActorNotFoundByNationality(ActorsNotFoundByNationalityException exception){
		ErrorStructure<String> es=new ErrorStructure<String>();
		es.setErrorCode(HttpStatus.NOT_FOUND.value());
		es.setEroorMessage(exception.getMessage());
		es.setError("Actor with the requested Nationality is not available in the database");
		return new ResponseEntity<ErrorStructure<String>>(es,HttpStatus.NOT_FOUND);
	}
	
	
}
