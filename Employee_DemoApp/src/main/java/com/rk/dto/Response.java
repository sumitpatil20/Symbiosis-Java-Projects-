package com.rk.dto;

import org.springframework.stereotype.Component;

import com.rk.util.Status;
@Component
public class Response {
	private Object response;
	private Status status;
	public Object getResponse() {
		return response;
	}
	public void setResponse(Object response) {
		this.response = response;
	}
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "Response [response=" + response + ", status=" + status + "]";
	}
	
}
