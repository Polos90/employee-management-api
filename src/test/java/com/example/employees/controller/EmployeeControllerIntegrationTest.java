package com.example.employees.controller;

import com.example.employees.constants.ApiPaths;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class EmployeeControllerIntegrationTest {
    @Autowired private MockMvc mockMvc;

    @Test
    void createAndRetrieveEmployeeShouldWork() throws Exception {
        String request = """
                [{
                  "firstName":"Ana",
                  "middleName":"Maria",
                  "paternalSurname":"Lopez",
                  "maternalSurname":"Garcia",
                  "age":30,
                  "sex":"F",
                  "birthDate":"10-01-1996",
                  "position":"Developer"
                }]
                """;

        mockMvc.perform(post(ApiPaths.EMPLOYEES)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$[0].id").exists())
                .andExpect(jsonPath("$[0].firstName").value("Ana"))
                .andExpect(jsonPath("$[0].active").value(true))
                .andExpect(jsonPath("$[0].createdAt").exists());
    }

    @Test
    void createShouldReturnBadRequestWhenRequiredFieldIsMissing() throws Exception {
        String request = "[{\"firstName\":\"\",\"age\":30}]";
        mockMvc.perform(post(ApiPaths.EMPLOYEES)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed"));
    }

    @Test
    void getUnknownEmployeeShouldReturnNotFound() throws Exception {
        mockMvc.perform(get(ApiPaths.EMPLOYEES + "/99999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void createShouldRejectInvalidDateFormat() throws Exception {
        String request = """
                [{"firstName":"Ana","paternalSurname":"Lopez","age":30,"sex":"F",
                "birthDate":"1996-01-10","position":"Developer"}]
                """;
        mockMvc.perform(post(ApiPaths.EMPLOYEES)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isBadRequest());
    }
}
