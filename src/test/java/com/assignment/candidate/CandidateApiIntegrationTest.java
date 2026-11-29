package com.assignment.candidate;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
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
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CandidateApiIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void cleanDatabase() throws Exception {
        mockMvc.perform(get("/api/candidates?size=1000"))
                .andExpect(status().isOk())
                .andDo(result -> {
                    String body = result.getResponse().getContentAsString();
                    Map<?, ?> page = objectMapper.readValue(body, Map.class);
                    Object content = page.get("content");
                    if (content instanceof Iterable<?> iterable) {
                        for (Object item : iterable) {
                            if (item instanceof Map<?, ?> map && map.get("id") != null) {
                                mockMvc.perform(delete("/api/candidates/" + map.get("id")))
                                        .andExpect(status().isNoContent());
                            }
                        }
                    }
                });
    }

    @Test
    void shouldCreateGetUpdateDeleteCandidate() throws Exception {
        String createPayload = objectMapper.writeValueAsString(Map.of(
                "firstName", "Ava",
                "lastName", "Stone",
                "email", "ava.stone@example.com",
                "phone", "+1 202 555 0198",
                "skills", "java,spring,sql",
                "yearsOfExperience", 5,
                "currentCompany", "TechWorks",
                "desiredRole", "Senior Backend Engineer",
                "city", "Berlin",
                "country", "Germany"
        ));

        String createResponse = mockMvc.perform(post("/api/candidates")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createPayload))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.email").value("ava.stone@example.com"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        Map<?, ?> created = objectMapper.readValue(createResponse, Map.class);
        Number id = (Number) created.get("id");

        mockMvc.perform(get("/api/candidates/" + id.longValue()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("Ava"));

        String updatePayload = objectMapper.writeValueAsString(Map.of(
                "firstName", "Ava",
                "lastName", "Stone",
                "email", "ava.stone@example.com",
                "phone", "+1 202 555 0198",
                "skills", "java,spring,sql,kafka",
                "yearsOfExperience", 6,
                "currentCompany", "TechWorks",
                "desiredRole", "Principal Backend Engineer",
                "city", "Berlin",
                "country", "Germany"
        ));

        mockMvc.perform(put("/api/candidates/" + id.longValue())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatePayload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.yearsOfExperience").value(6))
                .andExpect(jsonPath("$.skills").value("java,spring,sql,kafka"));

        mockMvc.perform(delete("/api/candidates/" + id.longValue()))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/candidates/" + id.longValue()))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldSearchAndFilterCandidates() throws Exception {
        createCandidate("Liam", "Lee", "liam@example.com", "java,spring", 3, "Berlin", "Germany");
        createCandidate("Mia", "Park", "mia@example.com", "python,django", 7, "Seoul", "South Korea");
        createCandidate("Noah", "Chen", "noah@example.com", "java,kafka", 9, "Berlin", "Germany");

        mockMvc.perform(get("/api/candidates")
                        .param("keyword", "java")
                        .param("city", "Berlin")
                        .param("minExperience", "5")
                        .param("maxExperience", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(1))
                .andExpect(jsonPath("$.content[0].email").value("noah@example.com"));
    }

    @Test
    void shouldRejectInvalidInput() throws Exception {
        String invalidPayload = objectMapper.writeValueAsString(Map.of(
                "firstName", "",
                "lastName", "Stone",
                "email", "not-an-email",
                "yearsOfExperience", -1
        ));

        mockMvc.perform(post("/api/candidates")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidPayload))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.details.length()").value(3));
    }

    private void createCandidate(
            String firstName,
            String lastName,
            String email,
            String skills,
            int yearsOfExperience,
            String city,
            String country
    ) throws Exception {
        String payload = objectMapper.writeValueAsString(Map.of(
                "firstName", firstName,
                "lastName", lastName,
                "email", email,
                "phone", "+1 202 555 0198",
                "skills", skills,
                "yearsOfExperience", yearsOfExperience,
                "currentCompany", "Company",
                "desiredRole", "Engineer",
                "city", city,
                "country", country
        ));

        mockMvc.perform(post("/api/candidates")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isCreated());
    }
}
