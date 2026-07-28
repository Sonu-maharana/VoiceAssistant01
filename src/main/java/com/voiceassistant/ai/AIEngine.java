package com.voiceassistant.ai;

public class AIEngine {

	private OllamaProvider provider;

	public AIEngine(){

	    provider = new OllamaProvider();

	}

    public String ask(String question) {

        return provider.generateResponse(question);

    }

}