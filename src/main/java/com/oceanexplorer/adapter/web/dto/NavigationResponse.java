package com.oceanexplorer.adapter.web.dto;

import java.util.List;

public class NavigationResponse {
    private int finalX;
    private int finalY;
    private String finalDirection;
    private List<int[]> path;

    public NavigationResponse() {}

    public NavigationResponse(int finalX, int finalY, String finalDirection, List<int[]> path) {
        this.finalX = finalX;
        this.finalY = finalY;
        this.finalDirection = finalDirection;
        this.path = path;
    }

    // Getters and setters
    public int getFinalX() { return finalX; }
    public void setFinalX(int finalX) { this.finalX = finalX; }
    
    public int getFinalY() { return finalY; }
    public void setFinalY(int finalY) { this.finalY = finalY; }
    
    public String getFinalDirection() { return finalDirection; }
    public void setFinalDirection(String finalDirection) { this.finalDirection = finalDirection; }
    
    public List<int[]> getPath() { return path; }
    public void setPath(List<int[]> path) { this.path = path; }
}
