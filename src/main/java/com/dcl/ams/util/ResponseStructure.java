package com.dcl.ams.util;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResponseStructure<S> {
	private int statusCode;
	private String message;
	private S data;
	
	
}
