// FILE: src/main/java/com/oceanexplorer/command/TurnRightCommand.java
package com.oceanexplorer.command;

import com.oceanexplorer.domain.model.Probe;

public class TurnRightCommand implements Command {
    @Override
    public void execute(Probe probe) {
        probe.turnRight();
    }
}
