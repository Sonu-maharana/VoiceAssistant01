package com.voiceassistant.model;

public class AssistantResponse {

	private String message;
	private boolean aiResponse;
	private boolean sucess;
	
	public AssistantResponse()
	{
		
	}
	
	public AssistantResponse(String message,boolean aiResponse,
			boolean sucess)
	{
		this.message = message;
		this.aiResponse = aiResponse;
		this.sucess = sucess;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public boolean isAiResponse() {
		return aiResponse;
	}

	public void setAiResponse(boolean aiResponse) {
		this.aiResponse = aiResponse;
	}

	public boolean isSucess() {
		return sucess;
	}

	public void setSucess(boolean sucess) {
		this.sucess = sucess;
	}
	
}
