package com.dcl.ams.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class ActorsNotFoundByNationalityException extends RuntimeException {	
	private String msg;
}
