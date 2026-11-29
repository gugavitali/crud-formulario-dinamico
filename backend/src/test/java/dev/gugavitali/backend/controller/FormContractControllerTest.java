package dev.gugavitali.backend.controller;

import dev.gugavitali.backend.dto.ComponentDetails;
import dev.gugavitali.backend.dto.ComponentType;
import dev.gugavitali.backend.dto.FormComponentContract;
import dev.gugavitali.backend.dto.FormContract;
import dev.gugavitali.backend.service.FormContractService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(FormContractController.class)
class FormContractControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private FormContractService formContractService;

    @Test
    @DisplayName("GET /api/forms/{id} deve retornar 200 e o contrato JSON quando o formulário existir")
    void shouldReturnFormContractWhenFound() throws Exception {
        FormContract contract = new FormContract(
                "form-1",
                "Ordem de Serviço",
                List.of(
                        new FormComponentContract(
                                "field-tech",
                                ComponentType.TEXT,
                                "Técnico Responsável",
                                new ComponentDetails(6, true, null)
                        )
                )
        );

        when(formContractService.findById("form-1")).thenReturn(Optional.of(contract));

        mockMvc.perform(get("/api/forms/form-1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("form-1"))
                .andExpect(jsonPath("$.title").value("Ordem de Serviço"))
                .andExpect(jsonPath("$.components[0].id").value("field-tech"))
                .andExpect(jsonPath("$.components[0].details.options").doesNotExist());
    }

    @Test
    @DisplayName("GET /api/forms/{id} deve retornar 404 quando o formulário não existir")
    void shouldReturnNotFoundWhenFormDoesNotExist() throws Exception {
        when(formContractService.findById("inexistente")).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/forms/inexistente"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("POST /api/forms/{id}/submissions deve retornar 201 quando a submissão for salva")
    void shouldReturnCreatedWhenSubmissionIsSaved() throws Exception {
        when(formContractService.saveSubmission(eq("form-1"), anyMap())).thenReturn(true);

        String payloadJson = """
                {
                  "field-tech": "Gustavo",
                  "field-priority": "Alta"
                }
                """;

        mockMvc.perform(post("/api/forms/form-1/submissions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payloadJson))
                .andExpect(status().isCreated());
    }

    @Test
    @DisplayName("POST /api/forms/{id}/submissions deve retornar 404 quando o formulário não existir")
    void shouldReturnNotFoundWhenSubmittingToUnknownForm() throws Exception {
        when(formContractService.saveSubmission(eq("inexistente"), anyMap())).thenReturn(false);

        mockMvc.perform(post("/api/forms/inexistente/submissions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isNotFound());
    }
}