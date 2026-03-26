package com.jspider.spring_boot_crud_with_mysql.exception;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class EmployeeExceptionHandler {

	@ExceptionHandler(value= MethodArgumentNotValidException.class)
	public ResponseEntity<?> methodArgumentNotValidException (MethodArgumentNotValidException exception){
		
		 Map<String, String> errorMap= new HashMap<String, String>();
		
		 FieldError fieldError= exception.getBindingResult().getFieldError();     
		 
		 List<ObjectError> errors= exception.getAllErrors();
		 
		  for(ObjectError objectError : errors) {
			  
			 String message=  objectError.getDefaultMessage();
			  String fieldName= ((FieldError) objectError).getField();
			  errorMap.put(fieldName, message);
		  }
	
		 
		 return ResponseEntity.badRequest().body(errorMap);
	}
	
	@ExceptionHandler(value= RuntimeException.class)
	public ResponseEntity<?> runtimeException(RuntimeException exception){
		
		
		String message= exception.getMessage();
		 exception.getStackTrace();
		 
		 return ResponseEntity.badRequest().body(message);
	}
	
}
