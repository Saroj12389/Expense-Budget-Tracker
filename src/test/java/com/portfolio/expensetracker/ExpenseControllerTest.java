package com.portfolio.expensetracker;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ExpenseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ExpenseRepository repository;

    @BeforeEach
    void setUp() {
        repository.deleteAll();
    }

    @Test
    void shouldAddAndRetrieveExpense() throws Exception {
        String json = "{\"title\":\"Coffee\",\"amount\":150.0,\"category\":\"Food\"}";

        mockMvc.perform(post("/api/expenses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Coffee"))
                .andExpect(jsonPath("$.amount").value(150.0));

        mockMvc.perform(get("/api/expenses"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].category").value("Food"));
    }

    @Test
    void shouldRejectNegativeAmountWithBadRequest() throws Exception {
        String invalidJson = "{\"title\":\"Invalid Item\",\"amount\":-50.0,\"category\":\"Food\"}";

        mockMvc.perform(post("/api/expenses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.amount").value("Amount must be greater than zero"));
    }

    @Test
    void shouldCalculateMonthlyBudgetSummary() throws Exception {
        mockMvc.perform(post("/api/expenses")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"Rent\",\"amount\":600.0,\"category\":\"Housing\"}"));

        mockMvc.perform(get("/api/expenses/summary?budget=1000"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalSpent").value(600.0))
                .andExpect(jsonPath("$.remainingBudget").value(400.0))
                .andExpect(jsonPath("$.overBudget").value(false));
    }
}
