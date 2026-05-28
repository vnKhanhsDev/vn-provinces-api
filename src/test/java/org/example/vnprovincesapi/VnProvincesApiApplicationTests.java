package org.example.vnprovincesapi;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class VnProvincesApiApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Value("${app.security.api-key}")
    private String apiKey;

    @Test
    @DisplayName("GET /api/v1/address/provinces without API key returns 401")
    void getProvinces_withoutApiKey_returns401() throws Exception {
        mockMvc.perform(get("/api/v1/address/provinces"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value("Invalid or missing API key"));
    }

    @Test
    @DisplayName("GET /api/v1/address/provinces with valid API key returns 200")
    void getProvinces_withValidApiKey_returns200() throws Exception {
        mockMvc.perform(get("/api/v1/address/provinces")
                        .header("X-API-KEY", apiKey))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data").isArray());
    }

    @Test
    @DisplayName("GET /actuator/health is publicly accessible without API key")
    void getActuatorHealth_withoutApiKey_returns200() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }

}
