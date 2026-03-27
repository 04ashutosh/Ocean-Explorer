// FILE: src/main/java/com/oceanexplorer/application/CommandProcessor.java
package com.oceanexplorer.application;

import com.oceanexplorer.command.Command;
import com.oceanexplorer.command.CommandFactory;
import com.oceanexplorer.domain.model.Probe;

public class CommandProcessor {
    private final Probe probe;
    private final CommandFactory commandFactory;

    public CommandProcessor(Probe probe, CommandFactory commandFactory) {
        this.probe = probe;
        this.commandFactory = commandFactory;
    }

    public void process(String commandSequence) {
        if (commandSequence == null || commandSequence.isEmpty()) {
            return;
        }

        for (char c : commandSequence.toCharArray()) {
            Command command = commandFactory.getCommand(c);
            command.execute(probe);
        }
    }
}
