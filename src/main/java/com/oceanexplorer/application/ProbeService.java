// FILE: src/main/java/com/oceanexplorer/application/ProbeService.java
package com.oceanexplorer.application;

import com.oceanexplorer.command.CommandFactory;
import com.oceanexplorer.domain.model.Grid;
import com.oceanexplorer.domain.model.Probe;
import com.oceanexplorer.util.PathPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProbeService {

    private static final Logger logger = LoggerFactory.getLogger(ProbeService.class);
    private final CommandFactory commandFactory;

    public ProbeService(CommandFactory commandFactory) {
        this.commandFactory = commandFactory;
    }

    public ProbeResult execute(ProbeConfig config) {
        logger.info("Initializing Ocean Explorer mission");
        Grid grid = new Grid(config.getGridWidth(), config.getGridHeight(), config.getObstacles());
        Probe probe = new Probe(config.getStartPosition(), config.getStartDirection(), grid);
        
        CommandProcessor processor = new CommandProcessor(probe, commandFactory);
        logger.info("Processing commands: {}", config.getCommands());
        processor.process(config.getCommands());
        
        ProbeResult result = new ProbeResult(
            probe.getCurrentPosition(),
            probe.getCurrentDirection(),
            probe.getVisitedPositions(),
            PathPrinter.format(probe.getVisitedPositions())
        );
        logger.info("Mission complete. Final position: {}", result.getFinalPosition());
        return result;
    }
}
