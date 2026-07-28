package com.voiceassistant.ai;


public class OllamaProvider {


    private OllamaClient client;


    public OllamaProvider() {

        client = new OllamaClient();

    }


    public String generateResponse(String input) {

        return client.generate(input);

    }

}