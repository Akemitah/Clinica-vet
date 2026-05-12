package com.c6bank.clinicavet.integration

import com.c6bank.clinicavet.entity.TutorRequest
import com.c6bank.clinicavet.repository.TutorRepository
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
class TutorControllerIntegrationTest {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @Autowired
    private lateinit var tutorRepository: TutorRepository

    @Autowired
    private lateinit var objectMapper: ObjectMapper

    @AfterEach
    fun cleanup() {
        tutorRepository.deleteAll()
    }

    @Test
    fun `should create tutor and return 201`() {
        val request = TutorRequest(
            name = "Ana Silva",
            email = "ana@email.com",
            password = "senha123",
            phone = "11999999999"
        )

        mockMvc.perform(
            post("/tutors")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
        )
            .andExpect(status().isCreated)
            .andExpect(jsonPath("$.name").value("Ana Silva"))
            .andExpect(jsonPath("$.email").value("ana@email.com"))
            .andExpect(jsonPath("$.active").value(true))
    }

    @Test
    fun `should return 409 when email already exists`() {
        val request = TutorRequest(
            name = "Ana Silva",
            email = "ana@email.com",
            password = "senha123",
            phone = "11999999999"
        )

        // First creation
        mockMvc.perform(
            post("/tutors")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
        ).andExpect(status().isCreated)

        // Duplicate
        mockMvc.perform(
            post("/tutors")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
        ).andExpect(status().isConflict)
    }

    @Test
    @WithMockUser
    fun `should return list of tutors`() {
        val request1 = TutorRequest("Ana", "ana@email.com", "senha123", "11999")
        val request2 = TutorRequest("Bruno", "bruno@email.com", "senha456", "11888")

        mockMvc.perform(
            post("/tutors").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request1))
        )
        mockMvc.perform(
            post("/tutors").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request2))
        )

        mockMvc.perform(get("/tutors"))
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.length()").value(2))
    }

    @Test
    @WithMockUser
    fun `should return 404 when tutor not found`() {
        mockMvc.perform(get("/tutors/9999"))
            .andExpect(status().isNotFound)
            .andExpect(jsonPath("$.internalCode").value("CV-1003"))
    }

    @Test
    @WithMockUser
    fun `should deactivate tutor on delete`() {
        val request = TutorRequest("Carlos", "carlos@email.com", "senha789", "11777")
        val result = mockMvc.perform(
            post("/tutors").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
        ).andReturn()

        val id = objectMapper.readTree(result.response.contentAsString)["id"].asInt()

        mockMvc.perform(delete("/tutors/$id"))
            .andExpect(status().isNoContent)

        val tutor = tutorRepository.findById(id).get()
        assert(!tutor.active)
    }
}
