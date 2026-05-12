package com.c6bank.clinicavet.controller

import com.c6bank.clinicavet.entity.ReportRequest
import com.c6bank.clinicavet.entity.ReportResponse
import com.c6bank.clinicavet.service.ReportService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/reports")
@Tag(name = "Reports", description = "Operações relacionadas a relatórios")
class ReportController(private val reportService: ReportService) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Criar relatório")
    fun create(@Valid @RequestBody request: ReportRequest): ReportResponse =
        reportService.create(request)

    @GetMapping
    @Operation(summary = "Listar todos os relatórios")
    fun findAll(): List<ReportResponse> =
        reportService.findAll()

    @GetMapping("/pet/{petId}")
    @Operation(summary = "Relatórios por pet")
    fun findByPet(@PathVariable petId: Int): List<ReportResponse> =
        reportService.findByPet(petId)

    @GetMapping("/vet/{vetId}")
    @Operation(summary = "Relatórios por veterinário")
    fun findByVet(@PathVariable vetId: Int): List<ReportResponse> =
        reportService.findByVet(vetId)

    @DeleteMapping("/{key}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Deletar relatório")
    fun delete(@PathVariable key: String) = reportService.delete(key)
}
