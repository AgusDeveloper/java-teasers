package com.example.javateasers.api;

import com.example.javateasers.api.controller.AlgorithmController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AlgorithmController.class)
class AlgorithmControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void returnsFibonacciResult() throws Exception {
        mockMvc.perform(get("/api/algorithms/fibonacci").param("n", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.input").value(10))
                .andExpect(jsonPath("$.result").value(55));
    }

    @Test
    void returnsMaximumIndexAndValue() throws Exception {
        mockMvc.perform(post("/api/algorithms/maximum-index")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"numbers":[2,4,6,3]}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.index").value(2))
                .andExpect(jsonPath("$.maximum").value(6));
    }

    @Test
    void returnsBadRequestForInvalidFibonacciInput() throws Exception {
        mockMvc.perform(get("/api/algorithms/fibonacci").param("n", "93"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("n must be between 0 and 92"));
    }

    @Test
    void returnsBadRequestForEmptyMaximumIndexInput() throws Exception {
        mockMvc.perform(post("/api/algorithms/maximum-index")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"numbers":[]}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("numbers must not be null or empty"));
    }

    @Test 
    void returnsPalyndromeResult() throws Exception {
        mockMvc.perform(post("/api/algorithms/palyndrome")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("\"racecar\""))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").value(true));

        mockMvc.perform(post("/api/algorithms/palyndrome")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("\"hello\""))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").value(false));
    }   

    @Test
    void returnsPairWithRequestedSum() throws Exception {
        mockMvc.perform(post("/api/algorithms/two-pointer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"numbers":[1,2,3,4,5],"target":9}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0]").value(4))
                .andExpect(jsonPath("$[1]").value(5));
    }
}
