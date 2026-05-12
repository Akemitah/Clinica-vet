package com.c6bank.clinicavet.controller

import com.c6bank.clinicavet.entity.VetPetRequest
import com.c6bank.clinicavet.entity.VetPetResponse
import com.c6bank.clinicavet.service.VetPetService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/vet-pets")
@Tag(name = "VetPets", description = "Relacionamento veterinário-pet (consultas)")
class VetPetController(private val vetPetService: VetPetService) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Criar vínculo veterinário-pet")
    fun create(@Valid @RequestBody request: VetPetRequest): VetPetResponse =
        vetPetService.create(request)

    @GetMapping("/pet/{petId}")
    @Operation(summary = "Listar veterinários de um pet")
    fun findByPet(@PathVariable petId: Int): List<VetPetResponse> =
        vetPetService.findByPet(petId)

    @GetMapping("/vet/{vetId}")
    @Operation(summary = "Listar pets de um veterinário")
    fun findByVet(@PathVariable vetId: Int): List<VetPetResponse> =
        vetPetService.findByVet(vetId)

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Remover vínculo veterinário-pet")
    fun delete(@PathVariable id: Int) = vetPetService.delete(id)
}
