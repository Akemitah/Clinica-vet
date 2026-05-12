package com.c6bank.clinicavet.entity

import com.c6bank.clinicavet.enums.PetStatus
import com.c6bank.clinicavet.enums.VetSpecialty
import jakarta.validation.constraints.*
import java.time.LocalDate

// ---- Tutor ----

data class TutorRequest(
    @field:NotBlank(message = "Nome é obrigatório")
    val name: String,

    @field:NotBlank(message = "Email é obrigatório")
    @field:Email(message = "Email inválido")
    val email: String,

    @field:NotBlank(message = "Senha é obrigatória")
    @field:Size(min = 6, message = "Senha deve ter no mínimo 6 caracteres")
    val password: String,

    @field:NotBlank(message = "Telefone é obrigatório")
    val phone: String
)

data class TutorResponse(
    val id: Int?,
    val name: String,
    val email: String,
    val phone: String,
    val active: Boolean
)

// ---- Pet ----

data class PetRequest(
    @field:NotBlank(message = "Nome é obrigatório")
    val name: String,

    @field:NotBlank(message = "Raça é obrigatória")
    val breed: String,

    @field:NotBlank(message = "Sexo é obrigatório")
    val sex: String,

    @field:NotNull(message = "Data de nascimento é obrigatória")
    val birthDate: LocalDate,

    @field:Positive(message = "Peso deve ser positivo")
    val weight: Double,

    val microchip: Boolean = false,
    val observations: String? = null,

    @field:NotNull(message = "Id do tutor é obrigatório")
    val tutorId: Int
)

data class PetResponse(
    val id: Int?,
    val name: String,
    val breed: String,
    val sex: String,
    val birthDate: LocalDate,
    val weight: Double,
    val microchip: Boolean,
    val status: PetStatus,
    val observations: String?,
    val tutorId: Int?
)

// ---- Vet ----

data class VetRequest(
    @field:NotBlank(message = "Nome é obrigatório")
    val name: String,

    @field:NotBlank(message = "CRMV é obrigatório")
    val crmv: String,

    @field:NotNull(message = "Especialidade é obrigatória")
    val specialty: VetSpecialty
)

data class VetResponse(
    val id: Int?,
    val name: String,
    val crmv: String,
    val specialty: VetSpecialty,
    val active: Boolean
)

// ---- VetPet ----

data class VetPetRequest(
    @field:NotNull(message = "Id do veterinário é obrigatório")
    val vetId: Int,

    @field:NotNull(message = "Id do pet é obrigatório")
    val petId: Int,

    val notes: String? = null
)

data class VetPetResponse(
    val id: Int?,
    val vetId: Int?,
    val vetName: String,
    val petId: Int?,
    val petName: String,
    val notes: String?
)

// ---- Report ----

data class ReportRequest(
    @field:NotBlank(message = "Chave é obrigatória")
    val key: String,

    @field:NotNull(message = "Id do pet é obrigatório")
    val petId: Int,

    @field:NotNull(message = "Id do veterinário é obrigatório")
    val vetId: Int,

    @field:NotBlank(message = "Descrição é obrigatória")
    val description: String
)

data class ReportResponse(
    val key: String,
    val petId: Int?,
    val petName: String,
    val vetId: Int?,
    val vetName: String,
    val description: String
)

// ---- Login ----

data class LoginRequest(
    val email: String,
    val password: String
)
