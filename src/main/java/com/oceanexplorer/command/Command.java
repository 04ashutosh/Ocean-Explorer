// FILE: src/main/java/com/oceanexplorer/command/Command.java
package com.oceanexplorer.command;

import com.oceanexplorer.domain.model.Probe;

/**
 * Interface for all probe commands following the Command pattern.
 */
public interface Command {
    void execute(Probe probe);
}
