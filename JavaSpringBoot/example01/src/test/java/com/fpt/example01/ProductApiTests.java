package com.fpt.example01;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import java.nio.file.Path;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ProductApiTests {
    @TempDir static Path directory;
    @Autowired MockMvc api;

    @DynamicPropertySource
    static void configure(DynamicPropertyRegistry properties) {
        properties.add("app.products-file", () -> directory.resolve("products.json").toString());
    }

    @Test
    void crud() throws Exception {
        String url = "/api/products";
        api.perform(post(url).contentType("application/json").content("""
                {"name":"Bút","price":5000}
                """)).andExpect(status().isCreated()).andExpect(jsonPath("$.id").value(1));
        api.perform(get(url)).andExpect(jsonPath("$[0].name").value("Bút"));
        api.perform(put(url + "/1").contentType("application/json").content("""
                {"name":"Bút","price":6000}
                """)).andExpect(status().isOk());
        api.perform(get(url + "/1")).andExpect(jsonPath("$.price").value(6000));
        api.perform(delete(url + "/1")).andExpect(status().isNoContent());
        api.perform(get(url + "/1")).andExpect(status().isNotFound());
    }

    @Test
    void rejectNegativePrice() throws Exception {
        api.perform(post("/api/products").contentType("application/json").content("""
                {"name":"Bút","price":-1}
                """)).andExpect(status().isBadRequest());
    }
}
