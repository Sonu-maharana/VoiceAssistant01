package com.voiceassistant.model;

import java.util.List;

import com.voiceassistant.command.Command;

public class Intent 
{
	private String name;
	private List<String> keywords;
	private Command command;
	public Intent(String name,List<String> keywords,Command command)
	{
		this.name = name;
		this.keywords = keywords;
		this.command = command;
	}
	
	public String getName()
	{
		return name;
	}
	
	public List<String> getKeyword()
	{
		return keywords;
	}
	public Command getCommand()
	{
		return command;
	}
}
