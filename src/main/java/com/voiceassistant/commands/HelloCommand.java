package com.voiceassistant.commands;

import com.voiceassistant.command.Command;
import com.voiceassistant.util.IntentMatcher;

public class HelloCommand implements Command
{
	@Override
	public String getName()
	{
		return "Hello";
	}
	
	@Override
	public String execute(String input)
	{
		return "Hello! How can I help you today?";
	}

}
