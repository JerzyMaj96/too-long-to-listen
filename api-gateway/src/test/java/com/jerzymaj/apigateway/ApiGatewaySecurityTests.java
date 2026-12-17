package com.jerzymaj.apigateway;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ApiGatewaySecurityTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturn401_WhenRequestHasNoToken() throws Exception {
        mockMvc.perform(get("/too-long-to-listen/api/v1/transcripts/1"))
                .andExpect(status().isUnauthorized());
    }
}
