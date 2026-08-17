package com.dcl.ams.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class ActorsNotFoundByIdException extends RuntimeException{
	private String  msg;
}
