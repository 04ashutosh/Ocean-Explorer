// FILE: src/test/java/com/oceanexplorer/domain/model/DirectionTest.java
package com.oceanexplorer.domain.model;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class DirectionTest {

    @Test
    void turnLeft_shouldRotateCounterClockwise() {
        assertThat(Direction.NORTH.turnLeft()).isEqualTo(Direction.WEST);
        assertThat(Direction.WEST.turnLeft()).isEqualTo(Direction.SOUTH);
        assertThat(Direction.SOUTH.turnLeft()).isEqualTo(Direction.EAST);
        assertThat(Direction.EAST.turnLeft()).isEqualTo(Direction.NORTH);
    }

    @Test
    void turnRight_shouldRotateClockwise() {
        assertThat(Direction.NORTH.turnRight()).isEqualTo(Direction.EAST);
        assertThat(Direction.EAST.turnRight()).isEqualTo(Direction.SOUTH);
        assertThat(Direction.SOUTH.turnRight()).isEqualTo(Direction.WEST);
        assertThat(Direction.WEST.turnRight()).isEqualTo(Direction.NORTH);
    }

    @Test
    void moveForward_shouldReturnCorrectPosition() {
        Position start = new Position(5, 5);
        assertThat(Direction.NORTH.moveForward(start)).isEqualTo(new Position(5, 6));
        assertThat(Direction.EAST.moveForward(start)).isEqualTo(new Position(6, 5));
        assertThat(Direction.SOUTH.moveForward(start)).isEqualTo(new Position(5, 4));
        assertThat(Direction.WEST.moveForward(start)).isEqualTo(new Position(4, 5));
    }

    @Test
    void moveBackward_shouldReturnCorrectPosition() {
        Position start = new Position(5, 5);
        assertThat(Direction.NORTH.moveBackward(start)).isEqualTo(new Position(5, 4));
        assertThat(Direction.EAST.moveBackward(start)).isEqualTo(new Position(4, 5));
        assertThat(Direction.SOUTH.moveBackward(start)).isEqualTo(new Position(5, 6));
        assertThat(Direction.WEST.moveBackward(start)).isEqualTo(new Position(6, 5));
    }
}
