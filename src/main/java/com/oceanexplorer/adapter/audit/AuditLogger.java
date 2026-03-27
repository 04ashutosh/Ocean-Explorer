package com.oceanexplorer.adapter.audit;

import com.oceanexplorer.adapter.web.dto.NavigationRequest;
import com.oceanexplorer.adapter.web.dto.NavigationResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class AuditLogger {
    private static final Logger logger = LoggerFactory.getLogger(AuditLogger.class);
    private final List<AuditLogEntry> auditTrail = new ArrayList<>();

    public void logNavigation(NavigationRequest request, NavigationResponse response) {
        AuditLogEntry entry = new AuditLogEntry(LocalDateTime.now(), request, response);
        auditTrail.add(entry);
        
        logger.info("AUDIT: Probe navigated from ({},{}) facing {} to ({},{}) facing {}. Commands executed: '{}'",
            request.getStartX(), request.getStartY(), request.getStartDirection(),
            response.getFinalX(), response.getFinalY(), response.getFinalDirection(),
            request.getCommands());
    }

    public List<AuditLogEntry> getAuditTrail() {
        return new ArrayList<>(auditTrail);
    }

    public static class AuditLogEntry {
        private final LocalDateTime timestamp;
        private final NavigationRequest request;
        private final NavigationResponse response;

        public AuditLogEntry(LocalDateTime timestamp, NavigationRequest request, NavigationResponse response) {
            this.timestamp = timestamp;
            this.request = request;
            this.response = response;
        }

        public LocalDateTime getTimestamp() { return timestamp; }
        public NavigationRequest getRequest() { return request; }
        public NavigationResponse getResponse() { return response; }
    }
}
