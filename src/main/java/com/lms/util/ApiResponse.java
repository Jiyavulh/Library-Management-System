package com.lms.util;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApiResponse<T> {
	private String message;
	private int StatusCode;
	private T data;
	
}
