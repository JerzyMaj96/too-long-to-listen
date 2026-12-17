package com.jerzymaj.uploadservice.integration;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import java.nio.file.Path;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class UploadControllerIntegrationTest {

    private static final String url = "/too-long-to-listen/api/v1/upload";

    @Autowired
    private MockMvc mockMvc;

    @TempDir
    static Path tempDir;

    @DynamicPropertySource
    static void overrideUploadDir(DynamicPropertyRegistry registry) {
        registry.add("storage.upload-dir", () -> tempDir.toString());
    }

    @Test
    public void testUploadFile() throws Exception {

        MockMultipartFile file = new MockMultipartFile("file", "test.mp3", "audio/mpeg", "audio".getBytes());

        mockMvc.perform(multipart(url)
                        .file(file)
                        .with(jwt()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("File uploaded successfully"));
    }

    @Test
    public void shouldReturn400_WhenExtensionNotAllowed() throws Exception {

        MockMultipartFile file = new MockMultipartFile("file", "test.exe", "audio/mpeg", "audio".getBytes());

        mockMvc.perform(multipart(url)
                        .file(file)
                        .with(jwt()))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.description").value("File type not allowed"));
    }

    @Test
    public void shouldReturn401_WhenNoToken() throws Exception {

        MockMultipartFile file = new MockMultipartFile("file", "test.mp3", "audio/mpeg", "audio".getBytes());

        mockMvc.perform(multipart(url)
                        .file(file))
                .andExpect(status().isUnauthorized());
    }
}
