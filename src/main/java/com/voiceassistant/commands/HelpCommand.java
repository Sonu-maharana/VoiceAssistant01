package com.voiceassistant.commands;

import com.voiceassistant.command.Command;

public class HelpCommand implements Command
{
	@Override
	public String getName()
	{
		return "help";
	}
	
	@Override
	public String execute(String input)
	{
		return """
				I can help you with : 
				• Time
                • Date
                • Greetings
                
                more features are comming soon.
				""";
	}
}
