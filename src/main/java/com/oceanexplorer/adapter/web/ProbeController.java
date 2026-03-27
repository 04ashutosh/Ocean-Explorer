package com.oceanexplorer.adapter.web;

import com.oceanexplorer.adapter.audit.AuditLogger;
import com.oceanexplorer.adapter.web.dto.NavigationRequest;
import com.oceanexplorer.adapter.web.dto.NavigationResponse;
import com.oceanexplorer.application.ProbeConfig;
import com.oceanexplorer.application.ProbeResult;
import com.oceanexplorer.application.ProbeService;
import com.oceanexplorer.command.CommandFactory;
import com.oceanexplorer.domain.model.Direction;
import com.oceanexplorer.domain.model.Position;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/probes")
public class ProbeController {

    private final ProbeService probeService;
    private final AuditLogger auditLogger;

    public ProbeController(AuditLogger auditLogger) {
        this.probeService = new ProbeService(new CommandFactory());
        this.auditLogger = auditLogger;
    }

    @PostMapping("/navigate")
    public ResponseEntity<NavigationResponse> navigate(@RequestBody NavigationRequest request) {
        Position startPosition = new Position(request.getStartX(), request.getStartY());
        Direction startDirection = Direction.valueOf(request.getStartDirection().toUpperCase());

        Set<Position> obstacles = new HashSet<>();
        if (request.getObstacles() != null) {
            for (int[] obs : request.getObstacles()) {
                if (obs.length >= 2) {
                    obstacles.add(new Position(obs[0], obs[1]));
                }
            }
        }

        ProbeConfig config = new ProbeConfig(
            request.getGridWidth(),
            request.getGridHeight(),
            obstacles,
            startPosition,
            startDirection,
            request.getCommands()
        );

        ProbeResult result = probeService.execute(config);

        List<int[]> path = result.getVisitedPath().stream()
            .map(p -> new int[]{p.getX(), p.getY()})
            .collect(Collectors.toList());

        NavigationResponse response = new NavigationResponse(
            result.getFinalPosition().getX(),
            result.getFinalPosition().getY(),
            result.getFinalDirection().name(),
            path
        );

        auditLogger.logNavigation(request, response);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/audit")
    public ResponseEntity<List<AuditLogger.AuditLogEntry>> getAuditTrail() {
        return ResponseEntity.ok(auditLogger.getAuditTrail());
    }
}
