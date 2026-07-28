package com.voiceassistant.command;

/**
 * Every assistant command must implement this interface.
 */
public interface Command {

    /**
     * Checks whether this command can handle the user's input.
     *
     * @param input User message
     * @return true if this command should execute
     */
	String getName();

    /**
     * Executes the command.
     *
     * @param input User message
     * @return Assistant response
     */
    String execute(String input);

}