// FILE: src/main/java/com/oceanexplorer/application/ProbeResult.java
package com.oceanexplorer.application;

import com.oceanexplorer.domain.model.Direction;
import com.oceanexplorer.domain.model.Position;
import java.util.Collections;
import java.util.List;

public class ProbeResult {
    private final Position finalPosition;
    private final Direction finalDirection;
    private final List<Position> visitedPath;
    private final String formattedPath;

    public ProbeResult(Position finalPosition, Direction finalDirection, List<Position> visitedPath, String formattedPath) {
        this.finalPosition = finalPosition;
        this.finalDirection = finalDirection;
        this.visitedPath = Collections.unmodifiableList(visitedPath);
        this.formattedPath = formattedPath;
    }

    public Position getFinalPosition() { return finalPosition; }
    public Direction getFinalDirection() { return finalDirection; }
    public List<Position> getVisitedPath() { return visitedPath; }
    public String getFormattedPath() { return formattedPath; }
}
