package com.c6bank.clinicavet.controller

import com.c6bank.clinicavet.entity.PetRequest
import com.c6bank.clinicavet.entity.PetResponse
import com.c6bank.clinicavet.enums.PetStatus
import com.c6bank.clinicavet.service.PetService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/pets")
@Tag(name = "Pets", description = "Operações relacionadas a pets")
class PetController(private val petService: PetService) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Criar pet")
    fun create(@Valid @RequestBody request: PetRequest): PetResponse =
        petService.create(request)

    @GetMapping
    @Operation(summary = "Listar pets")
    fun findAll(@RequestParam name: String?): List<PetResponse> =
        petService.findAll(name)

    @GetMapping("/{id}")
    @Operation(summary = "Buscar pet por ID")
    fun findById(@PathVariable id: Int): PetResponse =
        petService.findById(id)

    @GetMapping("/tutor/{tutorId}")
    @Operation(summary = "Buscar pets por tutor")
    fun findByTutor(@PathVariable tutorId: Int): List<PetResponse> =
        petService.findByTutor(tutorId)

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar pet")
    fun update(@PathVariable id: Int, @Valid @RequestBody request: PetRequest): PetResponse =
        petService.update(id, request)

    @PatchMapping("/{id}/status")
    @Operation(summary = "Atualizar status do pet")
    fun updateStatus(@PathVariable id: Int, @RequestParam status: PetStatus): PetResponse =
        petService.updateStatus(id, status)

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Desativar pet")
    fun delete(@PathVariable id: Int) = petService.delete(id)
}
