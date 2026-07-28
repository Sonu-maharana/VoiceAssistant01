package com.voiceassistant.commands;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import com.voiceassistant.command.Command;
import com.voiceassistant.util.IntentMatcher;

public class TimeCommand implements Command
{
	@Override
	public String getName()
	{
	 	return "time";
	 
	}
	
	@Override
	public String execute(String input)
	{
		LocalTime time = LocalTime.now();
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm:a");
		
		return "Current time is "+time.format(formatter);
	}
}
