package com.c6bank.clinicavet.controller

import com.c6bank.clinicavet.entity.VetRequest
import com.c6bank.clinicavet.entity.VetResponse
import com.c6bank.clinicavet.service.VetService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/vets")
@Tag(name = "Vets", description = "Operações relacionadas a veterinários")
class VetController(private val vetService: VetService) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Criar veterinário")
    fun create(@Valid @RequestBody request: VetRequest): VetResponse =
        vetService.create(request)

    @GetMapping
    @Operation(summary = "Listar veterinários")
    fun findAll(@RequestParam name: String?): List<VetResponse> =
        vetService.findAll(name)

    @GetMapping("/{id}")
    @Operation(summary = "Buscar veterinário por ID")
    fun findById(@PathVariable id: Int): VetResponse =
        vetService.findById(id)

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar veterinário")
    fun update(@PathVariable id: Int, @Valid @RequestBody request: VetRequest): VetResponse =
        vetService.update(id, request)

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Desativar veterinário")
    fun delete(@PathVariable id: Int) = vetService.delete(id)
}
