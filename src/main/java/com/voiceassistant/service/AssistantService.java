package com.voiceassistant.service;

import com.voiceassistant.command.CommandProcessor;

public class AssistantService {

    private final CommandProcessor processor;

    public AssistantService() {

        processor = new CommandProcessor();

    }

    public String process(String userInput) {

        return processor.process(userInput);

    }

}