package com.online.Zepto.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import com.online.Zepto.Entity.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(DuplicateProductException.class)
	public ResponseEntity<ErrorResponse> DuplicateProductExceptionHandler(DuplicateProductException dpex,WebRequest webReq){
		
		ErrorResponse errorResponse =  new ErrorResponse(
				                                       dpex.getMessage(),
				                                       webReq.getDescription(false),
				                                       "Duplicate Product Found");
		return new ResponseEntity<>(errorResponse,HttpStatus.CONFLICT);
		
	}
	
	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<ErrorResponse> ProductNotFoundExceptionHandler(ProductNotFoundException pnfex,WebRequest webReq){
		
		ErrorResponse errorResponse =  new ErrorResponse(
				                                       pnfex.getMessage(),
				                                       webReq.getDescription(false),
				                                       "Product Not Found");
		return new ResponseEntity<>(errorResponse,HttpStatus.NOT_FOUND);
		
	}

	

}
