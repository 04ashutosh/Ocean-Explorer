// FILE: src/main/java/com/oceanexplorer/util/PathPrinter.java
package com.oceanexplorer.util;

import com.oceanexplorer.domain.model.Position;
import java.util.List;
import java.util.stream.Collectors;

public class PathPrinter {
    
    private PathPrinter() {
        // Prevent instantiation
    }

    public static String format(List<Position> visited) {
        if (visited == null || visited.isEmpty()) {
            return "";
        }
        return visited.stream()
                .map(Position::toString)
                .collect(Collectors.joining(" -> "));
    }

    public static void print(List<Position> visited) {
        System.out.println(format(visited));
    }
}
