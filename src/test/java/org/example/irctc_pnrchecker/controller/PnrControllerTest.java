package org.example.irctc_pnrchecker.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
class PnrControllerTest {

    @Autowired
    private WebApplicationContext context;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    @Test
    void returnsStatusForValidSamplePnr() throws Exception {
        mockMvc.perform(get("/api/pnr/1234567890"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.pnrNumber").value("1234567890"))
                .andExpect(jsonPath("$.trainNumber").value("12951"))
                .andExpect(jsonPath("$.currentStatus").value("CNF"));
    }

    @Test
    void returnsBadRequestForInvalidPnrFormat() throws Exception {
        mockMvc.perform(get("/api/pnr/12345"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    void returnsNotFoundForUnknownPnr() throws Exception {
        mockMvc.perform(get("/api/pnr/9999999999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    void servesIndexHtmlAtRoot() throws Exception {
        mockMvc.perform(get("/index.html"))
                .andExpect(status().isOk());
    }
}
