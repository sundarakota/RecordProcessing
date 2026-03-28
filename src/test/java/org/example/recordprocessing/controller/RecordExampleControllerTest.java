package org.example.recordprocessing.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(RecordExampleController.class)
class RecordExampleControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getPerson_returns200WithExpectedFields() throws Exception {
        mockMvc.perform(get("/api/person"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John Doe"))
                .andExpect(jsonPath("$.age").value(30))
                .andExpect(jsonPath("$.email").value("john@example.com"));
    }

    @Test
    void getAllPeople_returns200WithArrayOfThree() throws Exception {
        mockMvc.perform(get("/api/people"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)));
    }

    @Test
    void getProcessedRecord_returns200WithExpectedFields() throws Exception {
        mockMvc.perform(get("/api/processed-record"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.data").value("Sample data"))
                .andExpect(jsonPath("$.status").value("COMPLETED"))
                .andExpect(jsonPath("$.processedAt").exists());
    }

    @Test
    void getPersonInfo_returns200WithExpectedText() throws Exception {
        mockMvc.perform(get("/api/person-info"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Eve Wilson")))
                .andExpect(content().string(containsString("27")));
    }
}
