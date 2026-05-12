package com.c6bank.clinicavet.controller

import com.c6bank.clinicavet.entity.TutorRequest
import com.c6bank.clinicavet.entity.TutorResponse
import com.c6bank.clinicavet.service.TutorService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/tutors")
@Tag(name = "Tutors", description = "Operações relacionadas a tutores")
class TutorController(private val tutorService: TutorService) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Criar tutor")
    fun create(@Valid @RequestBody request: TutorRequest): TutorResponse =
        tutorService.create(request)

    @GetMapping
    @Operation(summary = "Listar tutores")
    fun findAll(@RequestParam name: String?): List<TutorResponse> =
        tutorService.findAll(name)

    @GetMapping("/{id}")
    @Operation(summary = "Buscar tutor por ID")
    fun findById(@PathVariable id: Int): TutorResponse =
        tutorService.findById(id)

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar tutor")
    fun update(@PathVariable id: Int, @Valid @RequestBody request: TutorRequest): TutorResponse =
        tutorService.update(id, request)

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Desativar tutor")
    fun delete(@PathVariable id: Int) = tutorService.delete(id)
}
