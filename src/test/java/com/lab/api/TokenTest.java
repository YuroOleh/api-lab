package com.lab.api;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class TokenTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testTokenLifecycle() throws Exception {
        String registerJson = """
                {
                  "username": "john",
                  "password": "Password123",
                  "email": "john@example.com",
                  "birthday": "01-01-1999",
                  "phoneNumber": "+380123456789"
                }
                """;

        mockMvc.perform(post("/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(registerJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(true));
        System.out.println("Користувач успішно зареєстрований");

        String loginJson = """
                {
                  "username": "john",
                  "password": "Password123"
                }
                """;

        MvcResult loginResult = mockMvc.perform(post("/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loginJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(true))
                .andExpect(jsonPath("$.token").isNotEmpty())
                .andReturn();
        System.out.println("Користувач успішно залогінений");

        String responseBody = loginResult.getResponse().getContentAsString();
        String token = responseBody.replaceAll(".*\"token\":\"([^\"]+)\".*", "$1");
        assertNotNull(token);
        assertTrue(token.length() > 10);
        System.out.println("Отримано токен: " + token);

        MvcResult refreshResult = mockMvc.perform(post("/refresh")
                        .header("AuthToken", token))
                .andExpect(status().isOk())
                .andReturn();
        System.out.println("Токен успішно оновлено");

        String newToken = refreshResult.getResponse().getContentAsString();
        assertNotNull(newToken);
        System.out.println("Новий токен: " + newToken);

        mockMvc.perform(post("/invalidate")
                        .header("AuthToken", newToken))
                .andExpect(status().isOk());
        System.out.println("Токен успішно інвалідовано");

        mockMvc.perform(post("/refresh")
                        .header("AuthToken", newToken))
                .andExpect(status().isUnauthorized());
        System.out.println("Токен не валідний");
    }
}