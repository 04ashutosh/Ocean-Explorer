// FILE: src/test/java/com/oceanexplorer/application/CommandProcessorTest.java
package com.oceanexplorer.application;

import com.oceanexplorer.command.CommandFactory;
import com.oceanexplorer.domain.exception.InvalidCommandException;
import com.oceanexplorer.domain.model.Direction;
import com.oceanexplorer.domain.model.Grid;
import com.oceanexplorer.domain.model.Position;
import com.oceanexplorer.domain.model.Probe;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CommandProcessorTest {

    private Probe probe;
    private CommandProcessor processor;

    @BeforeEach
    void setUp() {
        Grid grid = new Grid(5, 5, Set.of());
        probe = new Probe(new Position(2, 2), Direction.NORTH, grid);
        CommandFactory factory = new CommandFactory();
        processor = new CommandProcessor(probe, factory);
    }

    @Test
    void process_shouldExecuteFullSequenceCorrectly() {
        // L -> WEST
        // F -> (1, 2)
        // R -> NORTH
        // F -> (1, 3)
        processor.process("LFRF");
        
        assertThat(probe.getCurrentPosition()).isEqualTo(new Position(1, 3));
        assertThat(probe.getCurrentDirection()).isEqualTo(Direction.NORTH);
    }

    @Test
    void process_shouldNoOpForEmptyInput() {
        processor.process("");
        
        assertThat(probe.getCurrentPosition()).isEqualTo(new Position(2, 2));
        assertThat(probe.getCurrentDirection()).isEqualTo(Direction.NORTH);
    }

    @Test
    void process_shouldNoOpForNullInput() {
        processor.process(null);
        
        assertThat(probe.getCurrentPosition()).isEqualTo(new Position(2, 2));
        assertThat(probe.getCurrentDirection()).isEqualTo(Direction.NORTH);
    }

    @Test
    void process_shouldThrowOnMixedValidAndInvalid() {
        assertThatThrownBy(() -> processor.process("FFXF"))
            .isInstanceOf(InvalidCommandException.class);
        
        // FFXF: The first two 'F's should still execute before it throws
        assertThat(probe.getCurrentPosition()).isEqualTo(new Position(2, 4));
    }
}
