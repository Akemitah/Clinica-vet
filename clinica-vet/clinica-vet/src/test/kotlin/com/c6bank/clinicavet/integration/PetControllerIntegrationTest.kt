package com.c6bank.clinicavet.integration

import com.c6bank.clinicavet.entity.PetRequest
import com.c6bank.clinicavet.entity.TutorRequest
import com.c6bank.clinicavet.repository.PetRepository
import com.c6bank.clinicavet.repository.TutorRepository
import com.fasterxml.jackson.databind.ObjectMapper
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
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
import java.time.LocalDate

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class PetControllerIntegrationTest {

    @Autowired private lateinit var mockMvc: MockMvc
    @Autowired private lateinit var petRepository: PetRepository
    @Autowired private lateinit var tutorRepository: TutorRepository
    @Autowired private lateinit var objectMapper: ObjectMapper

    private var tutorId: Int = 0

    @BeforeEach
    fun setup() {
        val tutorReq = TutorRequest("Tutor Teste", "tutor@email.com", "senha123", "11999")
        val result = mockMvc.perform(
            post("/tutors").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(tutorReq))
        ).andReturn()
        tutorId = objectMapper.readTree(result.response.contentAsString)["id"].asInt()
    }

    @AfterEach
    fun cleanup() {
        petRepository.deleteAll()
        tutorRepository.deleteAll()
    }

    private fun buildPetRequest(name: String = "Rex", tutorId: Int = this.tutorId) = PetRequest(
        name = name, breed = "Labrador", sex = "M",
        birthDate = LocalDate.of(2020, 1, 1), weight = 20.0, tutorId = tutorId
    )

    @Test
    @WithMockUser
    fun `should create pet and return 201`() {
        val request = buildPetRequest()

        mockMvc.perform(
            post("/pets").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
        )
            .andExpect(status().isCreated)
            .andExpect(jsonPath("$.name").value("Rex"))
            .andExpect(jsonPath("$.tutorId").value(tutorId))
    }

    @Test
    @WithMockUser
    fun `should return 400 when tutor already has 5 pets`() {
        repeat(5) { i ->
            mockMvc.perform(
                post("/pets").contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(buildPetRequest(name = "Pet$i")))
            ).andExpect(status().isCreated)
        }

        mockMvc.perform(
            post("/pets").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(buildPetRequest(name = "Sexto")))
        ).andExpect(status().isBadRequest)
            .andExpect(jsonPath("$.internalCode").value("CV-1001"))
    }

    @Test
    @WithMockUser
    fun `should return pets by tutor`() {
        mockMvc.perform(
            post("/pets").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(buildPetRequest("Rex")))
        )
        mockMvc.perform(
            post("/pets").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(buildPetRequest("Mia")))
        )

        mockMvc.perform(get("/pets/tutor/$tutorId"))
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.length()").value(2))
    }
}
