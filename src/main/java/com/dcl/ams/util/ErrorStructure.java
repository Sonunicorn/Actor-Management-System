package com.dcl.ams.util;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ErrorStructure<T> {
	private int errorCode;
	private String eroorMessage;
	private T error;
}
