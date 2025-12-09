package com.example.microservices;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class MicroservicesApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void commandesEndpointReturnsCommandeList() throws Exception {
        mockMvc.perform(get("/commandes").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].statut", notNullValue()));
    }

    @Test
    void stockEndpointListsDisponibilites() throws Exception {
        mockMvc.perform(get("/stock").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].produit", is("A100")))
                .andExpect(jsonPath("$[0].quantiteDisponible", is(12)));
    }

    @Test
    void conversionEndpointReturnsCalculatedMontant() throws Exception {
        mockMvc.perform(get("/conversion")
                        .param("montant", "100")
                        .param("taux", "1.05")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.montantConverti", is(105.00)));
    }

    @Test
    void conversionEndpointRejectsInvalidTaux() throws Exception {
        mockMvc.perform(get("/conversion")
                        .param("montant", "100")
                        .param("taux", "0")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }
}
