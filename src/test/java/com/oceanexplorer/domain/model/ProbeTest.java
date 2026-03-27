// FILE: src/test/java/com/oceanexplorer/domain/model/ProbeTest.java
package com.oceanexplorer.domain.model;

import com.oceanexplorer.domain.exception.InvalidStartingPositionException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ProbeTest {

    private Grid grid;

    @BeforeEach
    void setUp() {
        // Real grid with size 5x5 and an obstacle at (2,2)
        grid = new Grid(5, 5, Set.of(new Position(2, 2)));
    }

    @Test
    void constructor_shouldSetInitialState() {
        Position start = new Position(0, 0);
        Probe probe = new Probe(start, Direction.NORTH, grid);

        assertThat(probe.getCurrentPosition()).isEqualTo(start);
        assertThat(probe.getCurrentDirection()).isEqualTo(Direction.NORTH);
        assertThat(probe.getVisitedPositions()).containsExactly(start);
    }

    @Test
    void constructor_shouldThrowIfStartInvalid() {
        Position invalidStart = new Position(6, 6);
        assertThatThrownBy(() -> new Probe(invalidStart, Direction.NORTH, grid))
            .isInstanceOf(InvalidStartingPositionException.class);
    }

    @Test
    void moveForward_shouldUpdatePositionWhenValid() {
        Probe probe = new Probe(new Position(0, 0), Direction.NORTH, grid);
        probe.moveForward();
        
        assertThat(probe.getCurrentPosition()).isEqualTo(new Position(0, 1));
        assertThat(probe.getVisitedPositions()).containsExactly(
            new Position(0, 0), new Position(0, 1)
        );
    }

    @Test
    void moveBackward_shouldUpdatePositionWhenValid() {
        Probe probe = new Probe(new Position(0, 1), Direction.NORTH, grid);
        probe.moveBackward();

        assertThat(probe.getCurrentPosition()).isEqualTo(new Position(0, 0));
        assertThat(probe.getVisitedPositions()).containsExactly(
            new Position(0, 1), new Position(0, 0)
        );
    }

    @Test
    void moveForward_shouldIgnoreWhenOutOfBounds() {
        Probe probe = new Probe(new Position(0, 4), Direction.NORTH, grid);
        probe.moveForward();

        // Should stay at (0,4)
        assertThat(probe.getCurrentPosition()).isEqualTo(new Position(0, 4));
        assertThat(probe.getVisitedPositions()).containsExactly(new Position(0, 4));
    }

    @Test
    void moveForward_shouldIgnoreWhenObstacle() {
        Probe probe = new Probe(new Position(2, 1), Direction.NORTH, grid);
        probe.moveForward(); // Target is (2,2) which is an obstacle

        // Should stay at (2,1)
        assertThat(probe.getCurrentPosition()).isEqualTo(new Position(2, 1));
        assertThat(probe.getVisitedPositions()).containsExactly(new Position(2, 1));
    }

    @Test
    void turnLeft_shouldUpdateDirection() {
        Probe probe = new Probe(new Position(0, 0), Direction.NORTH, grid);
        probe.turnLeft();
        assertThat(probe.getCurrentDirection()).isEqualTo(Direction.WEST);
        
        // Turning doesn't add to visited positions
        assertThat(probe.getVisitedPositions()).hasSize(1);
    }

    @Test
    void turnRight_shouldUpdateDirection() {
        Probe probe = new Probe(new Position(0, 0), Direction.NORTH, grid);
        probe.turnRight();
        assertThat(probe.getCurrentDirection()).isEqualTo(Direction.EAST);
        
        // Turning doesn't add to visited positions
        assertThat(probe.getVisitedPositions()).hasSize(1);
    }
}
