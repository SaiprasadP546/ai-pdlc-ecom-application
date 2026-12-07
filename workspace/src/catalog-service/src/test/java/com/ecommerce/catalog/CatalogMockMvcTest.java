package com.ecommerce.catalog;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CatalogMockMvcTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void listsProducts() throws Exception {
        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").exists());
    }

    @Test
    void getsProductById() throws Exception {
        mockMvc.perform(get("/api/products/p1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("p1"));
    }

    @Test
    void unknownProductReturns404() throws Exception {
        mockMvc.perform(get("/api/products/missing"))
                .andExpect(status().isNotFound());
    }

    @Test
    void reservesStock() throws Exception {
        mockMvc.perform(post("/api/products/p1/reserve").param("quantity", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.stock").exists());
    }

    @Test
    void rejectsZeroQuantity() throws Exception {
        mockMvc.perform(post("/api/products/p1/reserve").param("quantity", "0"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void rejectsInsufficientStock() throws Exception {
        mockMvc.perform(post("/api/products/p1/reserve").param("quantity", "1000"))
                .andExpect(status().isConflict());
    }
}
