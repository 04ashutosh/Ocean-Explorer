package com.oceanexplorer.adapter.web.dto;

import java.util.List;

public class NavigationRequest {
    private int startX;
    private int startY;
    private String startDirection;
    private int gridWidth;
    private int gridHeight;
    private List<int[]> obstacles;
    private String commands;

    // Getters and setters
    public int getStartX() { return startX; }
    public void setStartX(int startX) { this.startX = startX; }
    
    public int getStartY() { return startY; }
    public void setStartY(int startY) { this.startY = startY; }
    
    public String getStartDirection() { return startDirection; }
    public void setStartDirection(String startDirection) { this.startDirection = startDirection; }
    
    public int getGridWidth() { return gridWidth; }
    public void setGridWidth(int gridWidth) { this.gridWidth = gridWidth; }
    
    public int getGridHeight() { return gridHeight; }
    public void setGridHeight(int gridHeight) { this.gridHeight = gridHeight; }
    
    public List<int[]> getObstacles() { return obstacles; }
    public void setObstacles(List<int[]> obstacles) { this.obstacles = obstacles; }
    
    public String getCommands() { return commands; }
    public void setCommands(String commands) { this.commands = commands; }
}
