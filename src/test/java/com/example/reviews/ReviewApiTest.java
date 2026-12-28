package com.example.reviews;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ReviewApiTest {

    @Autowired
    MockMvc mvc;

    @Test
    void createsReview() throws Exception {
        mvc.perform(post("/api/reviews")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"responseId":"resp-101","score":4,"feedback":"Good"}
                        """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").exists())
            .andExpect(jsonPath("$.score").value(4));
    }

    @Test
    void rejectsInvalidScore() throws Exception {
        mvc.perform(post("/api/reviews")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"responseId":"resp-102","score":9,"feedback":"Test"}
                        """))
            .andExpect(status().isBadRequest());
    }

    @Test
    void returns404WhenReviewIsMissing() throws Exception {
        mvc.perform(get("/api/reviews/999"))
            .andExpect(status().isNotFound());
    }
}