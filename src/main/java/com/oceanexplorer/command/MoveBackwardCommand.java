// FILE: src/main/java/com/oceanexplorer/command/MoveBackwardCommand.java
package com.oceanexplorer.command;

import com.oceanexplorer.domain.model.Probe;

public class MoveBackwardCommand implements Command {
    @Override
    public void execute(Probe probe) {
        probe.moveBackward();
    }
}
