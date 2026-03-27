// FILE: src/test/java/com/oceanexplorer/domain/model/GridTest.java
package com.oceanexplorer.domain.model;

import org.junit.jupiter.api.Test;
import java.util.Set;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class GridTest {

    @Test
    void constructor_shouldThrowIfDimensionsInvalid() {
        assertThatThrownBy(() -> new Grid(0, 5, Set.of()))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Grid(5, -1, null))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void isWithinBounds_shouldReturnTrueForValidPositions() {
        Grid grid = new Grid(5, 5, Set.of());
        assertThat(grid.isWithinBounds(new Position(0, 0))).isTrue();
        assertThat(grid.isWithinBounds(new Position(4, 4))).isTrue();
        assertThat(grid.isWithinBounds(new Position(2, 3))).isTrue();
    }

    @Test
    void isWithinBounds_shouldReturnFalseForInvalidPositions() {
        Grid grid = new Grid(5, 5, Set.of());
        assertThat(grid.isWithinBounds(new Position(-1, 0))).isFalse();
        assertThat(grid.isWithinBounds(new Position(0, -1))).isFalse();
        assertThat(grid.isWithinBounds(new Position(5, 4))).isFalse();
        assertThat(grid.isWithinBounds(new Position(4, 5))).isFalse();
    }

    @Test
    void hasObstacle_shouldReturnCorrectly() {
        Position obstacle = new Position(2, 2);
        Grid grid = new Grid(5, 5, Set.of(obstacle));
        
        assertThat(grid.hasObstacle(obstacle)).isTrue();
        assertThat(grid.hasObstacle(new Position(1, 1))).isFalse();
    }

    @Test
    void isValidPosition_shouldCombineBoundsAndObstacleChecks() {
        Position obstacle = new Position(2, 2);
        Grid grid = new Grid(5, 5, Set.of(obstacle));
        
        assertThat(grid.isValidPosition(new Position(1, 1))).isTrue(); // Valid
        assertThat(grid.isValidPosition(new Position(-1, 0))).isFalse(); // Out of bounds
        assertThat(grid.isValidPosition(obstacle)).isFalse(); // On obstacle
    }
}
