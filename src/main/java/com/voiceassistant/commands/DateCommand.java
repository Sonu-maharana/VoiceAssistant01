package com.voiceassistant.commands;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import com.voiceassistant.command.Command;
import com.voiceassistant.util.IntentMatcher;

public class DateCommand implements Command
{
	@Override
	public String getName()
	{
		return "Date";
	}
	
	@Override
	public String execute(String input)
	{
		LocalDate date = LocalDate.now();
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy");
		
		return "Today's date is "+ date.format(formatter);
	}
}
