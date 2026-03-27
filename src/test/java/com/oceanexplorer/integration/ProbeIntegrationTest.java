// FILE: src/test/java/com/oceanexplorer/integration/ProbeIntegrationTest.java
package com.oceanexplorer.integration;

import com.oceanexplorer.command.CommandFactory;
import com.oceanexplorer.application.ProbeConfig;
import com.oceanexplorer.application.ProbeResult;
import com.oceanexplorer.application.ProbeService;
import com.oceanexplorer.domain.model.Direction;
import com.oceanexplorer.domain.model.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class ProbeIntegrationTest {

    private ProbeService probeService;

    @BeforeEach
    void setUp() {
        probeService = new ProbeService(new CommandFactory());
    }

    @Test
    void scenario1_linearPathNoObstacles() {
        ProbeConfig config = new ProbeConfig(
            5, 5, Set.of(), 
            new Position(0, 0), Direction.EAST, 
            "FFFF"
        );
        ProbeResult result = probeService.execute(config);

        assertThat(result.getFinalPosition()).isEqualTo(new Position(4, 0));
        assertThat(result.getVisitedPath()).hasSize(5); // Start + 4 moves
    }

    @Test
    void scenario2_navigateAroundObstacle() {
        ProbeConfig config = new ProbeConfig(
            5, 5, Set.of(new Position(1, 0)), 
            new Position(0, 0), Direction.EAST, 
            "LFRFFR" // Reached (2,1) facing SOUTH
        );
        ProbeResult result = probeService.execute(config);

        assertThat(result.getFinalPosition()).isEqualTo(new Position(2, 1));
        assertThat(result.getFinalDirection()).isEqualTo(Direction.SOUTH);
    }

    @Test
    void scenario3_hitsBoundaryAndStays() {
        ProbeConfig config = new ProbeConfig(
            3, 3, Set.of(), 
            new Position(2, 2), Direction.NORTH, 
            "FFFF" // Only height is 3, valid Ys are 0,1,2.
        );
        ProbeResult result = probeService.execute(config);

        assertThat(result.getFinalPosition()).isEqualTo(new Position(2, 2));
    }

    @Test
    void scenario4_complexPathWithTurnsAndBacktracking() {
        ProbeConfig config = new ProbeConfig(
            5, 5, Set.of(), 
            new Position(2, 2), Direction.NORTH, 
            "FFLFFBBRRF"
        );
        ProbeResult result = probeService.execute(config);

        assertThat(result.getFinalPosition()).isEqualTo(new Position(3, 4));
        assertThat(result.getFinalDirection()).isEqualTo(Direction.EAST);
    }

    @Test
    void scenario5_allCommandsOnMinimalGrid() {
        ProbeConfig config = new ProbeConfig(
            1, 1, Set.of(), 
            new Position(0, 0), Direction.NORTH, 
            "FBLRB" // Fails boundaries but doesn't crash
        );
        ProbeResult result = probeService.execute(config);

        assertThat(result.getFinalPosition()).isEqualTo(new Position(0, 0));
        assertThat(result.getVisitedPath()).containsOnly(new Position(0, 0));
        assertThat(result.getFinalDirection()).isEqualTo(Direction.NORTH);
    }
}
