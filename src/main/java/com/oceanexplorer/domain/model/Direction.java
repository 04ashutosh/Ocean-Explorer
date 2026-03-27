// FILE: src/main/java/com/oceanexplorer/domain/model/Direction.java
package com.oceanexplorer.domain.model;

/**
 * Represents the four cardinal directions and their movement logic.
 */
public enum Direction {
    NORTH(0, 1),
    EAST(1, 0),
    SOUTH(0, -1),
    WEST(-1, 0);

    private final int dx;
    private final int dy;

    private static final Direction[] VALUES = values();

    Direction(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * Returns the direction 90 degrees counterclockwise.
     */
    public Direction turnLeft() {
        return VALUES[(this.ordinal() + 3) % 4];
    }

    /**
     * Returns the direction 90 degrees clockwise.
     */
    public Direction turnRight() {
        return VALUES[(this.ordinal() + 1) % 4];
    }

    /**
     * Returns the position one step ahead in this direction.
     */
    public Position moveForward(Position current) {
        return current.translate(dx, dy);
    }

    /**
     * Returns the position one step behind in this direction.
     */
    public Position moveBackward(Position current) {
        return current.translate(-dx, -dy);
    }
}
