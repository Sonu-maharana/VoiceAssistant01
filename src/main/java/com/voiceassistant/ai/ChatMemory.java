package com.voiceassistant.ai;

import java.util.ArrayList;
import java.util.List;

public class ChatMemory {

    private final List<Message> messages = new ArrayList<>();

    public ChatMemory() {

        messages.add(

            new Message(

                "system",

                """
                You are SONU AI.

                You are a professional AI assistant.

                Help with Java,
                Oracle,
                HTML,
                CSS,
                JavaScript,
                Interview Preparation.

                Keep answers concise and accurate.

                """
            )

        );

    }

    public void addUserMessage(String message) {

        messages.add(new Message("user", message));

    }

    public void addAssistantMessage(String message) {

        messages.add(new Message("assistant", message));

    }

    public List<Message> getMessages() {

        return messages;

    }

}