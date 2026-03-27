// FILE: src/main/java/com/oceanexplorer/command/CommandFactory.java
package com.oceanexplorer.command;

import com.oceanexplorer.domain.exception.InvalidCommandException;
import java.util.HashMap;
import java.util.Map;

/**
 * Factory for creating command instances based on character inputs.
 */
public class CommandFactory {
    private final Map<Character, Command> commandMap;

    public CommandFactory() {
        commandMap = new HashMap<>();
        // Stateless commands can be reused
        commandMap.put('F', new MoveForwardCommand());
        commandMap.put('B', new MoveBackwardCommand());
        commandMap.put('L', new TurnLeftCommand());
        commandMap.put('R', new TurnRightCommand());
    }

    /**
     * Maps a character to its corresponding Command instance.
     * Throws InvalidCommandException for unrecognized characters.
     */
    public Command getCommand(Character commandChar) {
        if (commandChar == null) {
            throw new IllegalArgumentException("Command character cannot be null");
        }
        
        char upperChar = Character.toUpperCase(commandChar);
        Command command = commandMap.get(upperChar);
        if (command == null) {
            throw new InvalidCommandException("Unrecognized command character: '" + commandChar + "'");
        }
        return command;
    }
}
