// FILE: src/main/java/com/oceanexplorer/domain/model/Grid.java
package com.oceanexplorer.domain.model;

import java.util.HashSet;
import java.util.Set;

/**
 * Represents the ocean floor grid, boundary, and obstacles.
 */
public class Grid {
    private final int width;
    private final int height;
    private final Set<Position> obstacles;

    public Grid(int width, int height, Set<Position> obstacles) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Grid dimensions must be greater than 0");
        }
        this.width = width;
        this.height = height;
        this.obstacles = obstacles != null ? new HashSet<>(obstacles) : new HashSet<>();
    }

    /**
     * Checks if a position is within the grid boundaries.
     */
    public boolean isWithinBounds(Position p) {
        return p.getX() >= 0 && p.getX() < width && p.getY() >= 0 && p.getY() < height;
    }

    /**
     * Checks if a position has an obstacle.
     */
    public boolean hasObstacle(Position p) {
        return obstacles.contains(p);
    }

    /**
     * Validates that a position is both within bounds and not on an obstacle.
     */
    public boolean isValidPosition(Position p) {
        return isWithinBounds(p) && !hasObstacle(p);
    }
}
