package com.c6bank.clinicavet.service.impl

import com.c6bank.clinicavet.entity.VetRequest
import com.c6bank.clinicavet.entity.VetResponse
import com.c6bank.clinicavet.enums.Errors
import com.c6bank.clinicavet.exception.ConflictException
import com.c6bank.clinicavet.exception.NotFoundException
import com.c6bank.clinicavet.model.VetModel
import com.c6bank.clinicavet.repository.VetRepository
import com.c6bank.clinicavet.service.VetService
import org.springframework.stereotype.Service

@Service
class VetServiceImpl(
    private val vetRepository: VetRepository
) : VetService {

    override fun create(request: VetRequest): VetResponse {
        if (vetRepository.existsByCrmv(request.crmv)) {
            throw ConflictException(Errors.CV6003)
        }
        val vet = VetModel(name = request.name, crmv = request.crmv, specialty = request.specialty)
        return vetRepository.save(vet).toResponse()
    }

    override fun findAll(name: String?): List<VetResponse> {
        return if (name != null) {
            vetRepository.findByNameContaining(name).map { it.toResponse() }
        } else {
            vetRepository.findAll().map { it.toResponse() }
        }
    }

    override fun findById(id: Int): VetResponse =
        getVetOrThrow(id).toResponse()

    override fun update(id: Int, request: VetRequest): VetResponse {
        val vet = getVetOrThrow(id)
        vet.name = request.name
        vet.crmv = request.crmv
        vet.specialty = request.specialty
        return vetRepository.save(vet).toResponse()
    }

    override fun delete(id: Int) {
        val vet = getVetOrThrow(id)
        vet.active = false
        vetRepository.save(vet)
    }

    private fun getVetOrThrow(id: Int): VetModel =
        vetRepository.findById(id).orElseThrow { NotFoundException(Errors.CV6001, listOf(id)) }

    private fun VetModel.toResponse() = VetResponse(
        id = id, name = name, crmv = crmv, specialty = specialty, active = active
    )
}
