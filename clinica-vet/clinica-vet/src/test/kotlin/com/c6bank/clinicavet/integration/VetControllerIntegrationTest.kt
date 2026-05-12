package com.c6bank.clinicavet.integration

import com.c6bank.clinicavet.entity.VetRequest
import com.c6bank.clinicavet.enums.VetSpecialty
import com.c6bank.clinicavet.repository.VetRepository
import com.fasterxml.jackson.databind.ObjectMapper
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.http.MediaType
import org.springframework.security.test.context.support.WithMockUser
import org.springframework.test.context.ActiveProfiles
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.*

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class VetControllerIntegrationTest {

    @Autowired private lateinit var mockMvc: MockMvc
    @Autowired private lateinit var vetRepository: VetRepository
    @Autowired private lateinit var objectMapper: ObjectMapper

    @AfterEach
    fun cleanup() { vetRepository.deleteAll() }

    @Test
    @WithMockUser
    fun `should create vet and return 201`() {
        val request = VetRequest("Dr. House", "CRMV-SP-12345", VetSpecialty.CLINICO_GERAL)

        mockMvc.perform(
            post("/vets").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
        )
            .andExpect(status().isCreated)
            .andExpect(jsonPath("$.name").value("Dr. House"))
            .andExpect(jsonPath("$.crmv").value("CRMV-SP-12345"))
            .andExpect(jsonPath("$.active").value(true))
    }

    @Test
    @WithMockUser
    fun `should return 409 when CRMV already exists`() {
        val request = VetRequest("Dr. House", "CRMV-SP-12345", VetSpecialty.CLINICO_GERAL)

        mockMvc.perform(
            post("/vets").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
        ).andExpect(status().isCreated)

        mockMvc.perform(
            post("/vets").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request.copy(name = "Outro")))
        ).andExpect(status().isConflict)
            .andExpect(jsonPath("$.internalCode").value("CV-6003"))
    }

    @Test
    @WithMockUser
    fun `should deactivate vet on delete`() {
        val request = VetRequest("Dra. Ana", "CRMV-SP-99999", VetSpecialty.DERMATOLOGIA)
        val result = mockMvc.perform(
            post("/vets").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
        ).andReturn()

        val id = objectMapper.readTree(result.response.contentAsString)["id"].asInt()

        mockMvc.perform(delete("/vets/$id"))
            .andExpect(status().isNoContent)

        val vet = vetRepository.findById(id).get()
        assert(!vet.active)
    }
}
