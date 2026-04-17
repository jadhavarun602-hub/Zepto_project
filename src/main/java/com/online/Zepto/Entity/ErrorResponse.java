package com.online.Zepto.Entity;

import java.time.LocalDateTime;


public class ErrorResponse {
	
	LocalDateTime timeStamp;
	String errorMsg;
	String errorDetails;
	String errorCode;
	
	
	public ErrorResponse(String errorMsg, String errorDetails, String errorCode) {
		this.timeStamp = LocalDateTime.now();
		this.errorMsg = errorMsg;
		this.errorDetails = errorDetails;
		this.errorCode = errorCode;
	}

	

	public ErrorResponse() {
		super();
	}



	public LocalDateTime getTimeStamp() {
		return timeStamp;
	}


	public void setTimeStamp(LocalDateTime timeStamp) {
		this.timeStamp = timeStamp;
	}


	public String getErrorMsg() {
		return errorMsg;
	}


	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}


	public String getErrorDetails() {
		return errorDetails;
	}


	public void setErrorDetails(String errorDetails) {
		this.errorDetails = errorDetails;
	}


	public String getErrorCode() {
		return errorCode;
	}


	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}
	
	
	
	
	

}
