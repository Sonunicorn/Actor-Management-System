package com.dcl.ams.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class ActorsNotFoundByNameException extends RuntimeException{
	private String msg;
}
