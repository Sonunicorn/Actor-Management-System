package com.dcl.ams.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class ActorsNotFoundByIndustryException extends RuntimeException{
	private String msg;
}
