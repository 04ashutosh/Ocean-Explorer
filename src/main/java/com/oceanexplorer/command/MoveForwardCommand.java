// FILE: src/main/java/com/oceanexplorer/command/MoveForwardCommand.java
package com.oceanexplorer.command;

import com.oceanexplorer.domain.model.Probe;

public class MoveForwardCommand implements Command {
    @Override
    public void execute(Probe probe) {
        probe.moveForward();
    }
}
