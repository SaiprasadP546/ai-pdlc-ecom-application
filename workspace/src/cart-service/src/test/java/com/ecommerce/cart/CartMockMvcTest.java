package com.ecommerce.cart;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CartMockMvcTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void getsEmptyCart() throws Exception {
        mockMvc.perform(get("/api/cart")).andExpect(status().isOk());
    }

    @Test
    void addsCartItem() throws Exception {
        mockMvc.perform(post("/api/cart/items")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"productId\":\"p1\",\"quantity\":2}"))
                .andExpect(status().isOk());
    }

    @Test
    void rejectsZeroQuantity() throws Exception {
        mockMvc.perform(post("/api/cart/items")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"productId\":\"p1\",\"quantity\":0}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void unknownProductReturns404() throws Exception {
        mockMvc.perform(post("/api/cart/items")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"productId\":\"missing\",\"quantity\":1}"))
                .andExpect(status().isNotFound());
    }

    @Test
    void rejectsInsufficientStock() throws Exception {
        mockMvc.perform(post("/api/cart/items")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"productId\":\"p1\",\"quantity\":100}"))
                .andExpect(status().isConflict());
    }

    @Test
    void updatesAndRemovesCartItem() throws Exception {
        mockMvc.perform(post("/api/cart/items")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"productId\":\"p2\",\"quantity\":1}"))
                .andExpect(status().isOk());

        mockMvc.perform(put("/api/cart/items/p2")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"quantity\":2}"))
                .andExpect(status().isOk());

        mockMvc.perform(delete("/api/cart/items/p2"))
                .andExpect(status().isNoContent());
    }
}
