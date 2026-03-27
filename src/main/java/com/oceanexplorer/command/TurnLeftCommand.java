// FILE: src/main/java/com/oceanexplorer/command/TurnLeftCommand.java
package com.oceanexplorer.command;

import com.oceanexplorer.domain.model.Probe;

public class TurnLeftCommand implements Command {
    @Override
    public void execute(Probe probe) {
        probe.turnLeft();
    }
}
