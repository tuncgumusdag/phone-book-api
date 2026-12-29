package io.github.celikgumusdag.phonebook.contact.api;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(properties = "phonebook.demo-data=false")
@AutoConfigureMockMvc
class ContactApiTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void createsSearchesReplacesAndDeletes() throws Exception {
        String location = mvc.perform(post("/api/v1/contacts").contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"firstName": "Grace", "lastName": "Hopper",
                                 "phoneNumbers": ["+31 6 0000 0004"], "emails": ["grace@example.com"],
                                 "birthday": "1906-12-09"}"""))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andReturn().getResponse().getHeader("Location");

        for (String query : new String[] {"grace hop", "0000 0004", "GRACE@EXAMPLE"}) {
            mvc.perform(get("/api/v1/contacts").param("q", query))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.totalItems").value(1))
                    .andExpect(jsonPath("$.items[0].phoneNumbers[0]").value("+31600000004"));
        }
        mvc.perform(get("/api/v1/contacts").param("q", "%"))
                .andExpect(jsonPath("$.totalItems").value(0));

        mvc.perform(put(location).contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"firstName": "Grace", "lastName": "Murray", "phoneNumbers": ["+31600000005"]}"""))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.lastName").value("Murray"))
                .andExpect(jsonPath("$.emails").isEmpty());

        mvc.perform(delete(location)).andExpect(status().isNoContent());
        mvc.perform(get(location)).andExpect(status().isNotFound());
        mvc.perform(delete(location)).andExpect(status().isNotFound());
    }

    @Test
    void rejectsInvalidInput() throws Exception {
        mvc.perform(post("/api/v1/contacts").contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"firstName": " ", "lastName": "Hopper", "phoneNumbers": ["12"]}"""))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.firstName").exists())
                .andExpect(jsonPath("$.errors['phoneNumbers[0]']").exists());
        mvc.perform(get("/api/v1/contacts").param("size", "1000"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void servesHealthAndDocs() throws Exception {
        mvc.perform(get("/actuator/health/readiness")).andExpect(status().isOk());
        mvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paths['/api/v1/contacts']").exists());
    }
}
