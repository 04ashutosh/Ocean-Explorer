// FILE: src/main/java/com/oceanexplorer/application/ProbeConfig.java
package com.oceanexplorer.application;

import com.oceanexplorer.domain.model.Direction;
import com.oceanexplorer.domain.model.Position;
import java.util.Collections;
import java.util.Set;

public class ProbeConfig {
    private final int gridWidth;
    private final int gridHeight;
    private final Set<Position> obstacles;
    private final Position startPosition;
    private final Direction startDirection;
    private final String commands;

    public ProbeConfig(int gridWidth, int gridHeight, Set<Position> obstacles, 
                       Position startPosition, Direction startDirection, String commands) {
        this.gridWidth = gridWidth;
        this.gridHeight = gridHeight;
        this.obstacles = obstacles != null ? obstacles : Collections.emptySet();
        this.startPosition = startPosition;
        this.startDirection = startDirection;
        this.commands = commands;
    }

    public int getGridWidth() { return gridWidth; }
    public int getGridHeight() { return gridHeight; }
    public Set<Position> getObstacles() { return obstacles; }
    public Position getStartPosition() { return startPosition; }
    public Direction getStartDirection() { return startDirection; }
    public String getCommands() { return commands; }
}
