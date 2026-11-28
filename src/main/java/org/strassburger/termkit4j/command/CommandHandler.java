package org.strassburger.termkit4j.command;

import org.strassburger.termkit4j.command.exceptions.CommandException;

@FunctionalInterface
public interface CommandHandler {
    void handle(CommandContext context) throws CommandException;
}
