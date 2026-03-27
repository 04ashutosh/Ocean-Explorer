package com.oceanexplorer.adapter.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.oceanexplorer.adapter.audit.AuditLogger;
import com.oceanexplorer.adapter.web.dto.NavigationRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProbeController.class)
@Import({AuditLogger.class, GlobalExceptionHandler.class})
class ProbeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void navigate_shouldReturnNavigationResponse() throws Exception {
        NavigationRequest request = new NavigationRequest();
        request.setStartX(0);
        request.setStartY(0);
        request.setStartDirection("NORTH");
        request.setGridWidth(5);
        request.setGridHeight(5);
        request.setObstacles(List.of(new int[]{2, 2}));
        request.setCommands("FFRFF");

        mockMvc.perform(post("/api/v1/probes/navigate")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.finalX").value(1))
               .andExpect(jsonPath("$.finalY").value(2))
               .andExpect(jsonPath("$.finalDirection").value("EAST"));
    }

    @Test
    void navigate_shouldReturnBadRequestOnInvalidDirection() throws Exception {
        NavigationRequest request = new NavigationRequest();
        request.setStartX(0);
        request.setStartY(0);
        request.setStartDirection("INVALID");
        request.setGridWidth(5);
        request.setGridHeight(5);
        request.setCommands("F");

        mockMvc.perform(post("/api/v1/probes/navigate")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
               .andExpect(status().isBadRequest());
    }

    @Test
    void getAuditTrail_shouldReturnList() throws Exception {
        mockMvc.perform(get("/api/v1/probes/audit"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$").isArray());
    }
}
