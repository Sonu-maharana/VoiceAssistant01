package com.voiceassistant.command;

import com.voiceassistant.ai.AIEngine;
import java.util.ArrayList;
import java.util.List;

import com.voiceassistant.commands.DateCommand;
import com.voiceassistant.commands.HelloCommand;
import com.voiceassistant.commands.HelpCommand;
import com.voiceassistant.commands.TimeCommand;
import com.voiceassistant.model.Intent;
import com.voiceassistant.util.IntentMatcher;

public class CommandProcessor {

    private final List<Intent> intents;

    private final IntentMatcher matcher;
    
    private final AIEngine aiEngine;

    
    
    public CommandProcessor() {

        intents = new ArrayList<>();

        matcher = new IntentMatcher();

        aiEngine = new AIEngine();
        registerCommands();

    }
    
    

    /**
     * Register all assistant commands.
     */
    private void registerCommands() {

        intents.add(
                new Intent(
                        "HELLO",
                        List.of(
                                "hello",
                                "hi",
                                "hey",
                                "good morning",
                                "good evening"
                        ),
                        new HelloCommand()
                )
        );

        intents.add(
                new Intent(
                        "TIME",
                        List.of(
                                "time",
                                "clock",
                                "current time",
                                "time now",
                                "what time"
                        ),
                        new TimeCommand()
                )
        );

        intents.add(
                new Intent(
                        "DATE",
                        List.of(
                                "date",
                                "today",
                                "current date",
                                "today's date"
                        ),
                        new DateCommand()
                )
        );

        intents.add(
                new Intent(
                        "HELP",
                        List.of(
                                "help",
                                "commands",
                                "assist",
                                "support"
                        ),
                        new HelpCommand()
                )
        );

    }

    /**
     * Process user message.
     */
    public String process(String input) {

        if (input == null || input.trim().isEmpty()) {

            return "Please say something.";

        }

        Intent intent = matcher.match(input, intents);

        if (intent != null) {

            return intent.getCommand().execute(input);

        }

        /*
         * AI will be called here later.
         */

        return aiEngine.ask(input);

    }

}