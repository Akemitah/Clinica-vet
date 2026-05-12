package com.c6bank.clinicavet.service.impl

import com.c6bank.clinicavet.entity.ReportRequest
import com.c6bank.clinicavet.entity.ReportResponse
import com.c6bank.clinicavet.enums.Errors
import com.c6bank.clinicavet.exception.ConflictException
import com.c6bank.clinicavet.exception.NotFoundException
import com.c6bank.clinicavet.model.PetModel
import com.c6bank.clinicavet.model.ReportModel
import com.c6bank.clinicavet.model.VetModel
import com.c6bank.clinicavet.repository.PetRepository
import com.c6bank.clinicavet.repository.ReportRepository
import com.c6bank.clinicavet.repository.VetRepository
import com.c6bank.clinicavet.service.ReportService
import org.springframework.stereotype.Service

@Service
class ReportServiceImpl(
    private val reportRepository: ReportRepository,
    private val petRepository: PetRepository,
    private val vetRepository: VetRepository
) : ReportService {

    override fun create(request: ReportRequest): ReportResponse {
        if (reportRepository.existsByKey(request.key)) {
            throw ConflictException(Errors.CV5001, listOf(request.key))
        }
        val pet = getPetOrThrow(request.petId)
        val vet = getVetOrThrow(request.vetId)
        val report = ReportModel(key = request.key, pet = pet, vet = vet, description = request.description)
        return reportRepository.save(report).toResponse()
    }

    override fun findAll(): List<ReportResponse> =
        reportRepository.findAll().map { it.toResponse() }

    override fun findByPet(petId: Int): List<ReportResponse> =
        reportRepository.findByPetId(petId).map { it.toResponse() }

    override fun findByVet(vetId: Int): List<ReportResponse> =
        reportRepository.findByVetId(vetId).map { it.toResponse() }

    override fun delete(key: String) {
        val report = reportRepository.findById(key)
            .orElseThrow { NotFoundException(Errors.CV5001, listOf(key)) }
        reportRepository.delete(report)
    }

    private fun getPetOrThrow(id: Int): PetModel =
        petRepository.findById(id).orElseThrow { NotFoundException(Errors.CV2001, listOf(id)) }

    private fun getVetOrThrow(id: Int): VetModel =
        vetRepository.findById(id).orElseThrow { NotFoundException(Errors.CV6001, listOf(id)) }

    private fun ReportModel.toResponse() = ReportResponse(
        key = key,
        petId = pet.id,
        petName = pet.name,
        vetId = vet.id,
        vetName = vet.name,
        description = description
    )
}
