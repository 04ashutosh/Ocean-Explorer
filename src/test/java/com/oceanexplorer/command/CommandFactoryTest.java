// FILE: src/test/java/com/oceanexplorer/command/CommandFactoryTest.java
package com.oceanexplorer.command;

import com.oceanexplorer.domain.exception.InvalidCommandException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CommandFactoryTest {
    private CommandFactory factory;

    @BeforeEach
    void setUp() {
        factory = new CommandFactory();
    }

    @Test
    void getCommand_shouldReturnCorrectCommandForValidChars() {
        assertThat(factory.getCommand('F')).isInstanceOf(MoveForwardCommand.class);
        assertThat(factory.getCommand('B')).isInstanceOf(MoveBackwardCommand.class);
        assertThat(factory.getCommand('L')).isInstanceOf(TurnLeftCommand.class);
        assertThat(factory.getCommand('R')).isInstanceOf(TurnRightCommand.class);
    }

    @Test
    void getCommand_shouldBeCaseInsensitive() {
        assertThat(factory.getCommand('f')).isInstanceOf(MoveForwardCommand.class);
        assertThat(factory.getCommand('b')).isInstanceOf(MoveBackwardCommand.class);
        assertThat(factory.getCommand('l')).isInstanceOf(TurnLeftCommand.class);
        assertThat(factory.getCommand('r')).isInstanceOf(TurnRightCommand.class);
    }

    @Test
    void getCommand_shouldThrowInvalidCommandExceptionForUnknownChar() {
        assertThatThrownBy(() -> factory.getCommand('X'))
            .isInstanceOf(InvalidCommandException.class)
            .hasMessageContaining("'X'");
    }

    @Test
    void getCommand_shouldThrowExceptionForNullCharacter() {
        assertThatThrownBy(() -> factory.getCommand(null))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
