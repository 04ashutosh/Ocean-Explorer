// FILE: src/main/java/com/oceanexplorer/domain/model/Probe.java
package com.oceanexplorer.domain.model;

import com.oceanexplorer.domain.exception.InvalidStartingPositionException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Core domain entity representing the remotely operated probe.
 */
public class Probe {
    private Position currentPosition;
    private Direction currentDirection;
    private final Grid grid;
    private final List<Position> visitedPositions;

    public Probe(Position startPosition, Direction direction, Grid grid) {
        if (!grid.isValidPosition(startPosition)) {
            throw new InvalidStartingPositionException("Start position is invalid: " + startPosition);
        }
        this.currentPosition = startPosition;
        this.currentDirection = direction;
        this.grid = grid;
        this.visitedPositions = new ArrayList<>();
        this.visitedPositions.add(startPosition);
    }

    /**
     * Internal movement with boundary and obstacle validation.
     */
    private void move(int dx, int dy) {
        Position newPosition = currentPosition.translate(dx, dy);
        if (grid.isValidPosition(newPosition)) {
            currentPosition = newPosition;
            visitedPositions.add(currentPosition);
        }
    }

    public void moveForward() {
        Position target = currentDirection.moveForward(currentPosition);
        move(target.getX() - currentPosition.getX(), target.getY() - currentPosition.getY());
    }

    public void moveBackward() {
        Position target = currentDirection.moveBackward(currentPosition);
        move(target.getX() - currentPosition.getX(), target.getY() - currentPosition.getY());
    }

    public void turnLeft() {
        currentDirection = currentDirection.turnLeft();
    }

    public void turnRight() {
        currentDirection = currentDirection.turnRight();
    }

    public List<Position> getVisitedPositions() {
        return Collections.unmodifiableList(visitedPositions);
    }

    public Position getCurrentPosition() {
        return currentPosition;
    }

    public Direction getCurrentDirection() {
        return currentDirection;
    }
}
