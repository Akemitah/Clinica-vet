package com.c6bank.clinicavet.service.impl

import com.c6bank.clinicavet.entity.VetPetRequest
import com.c6bank.clinicavet.entity.VetPetResponse
import com.c6bank.clinicavet.enums.Errors
import com.c6bank.clinicavet.exception.ConflictException
import com.c6bank.clinicavet.exception.NotFoundException
import com.c6bank.clinicavet.model.PetModel
import com.c6bank.clinicavet.model.VetModel
import com.c6bank.clinicavet.model.VetPetModel
import com.c6bank.clinicavet.repository.PetRepository
import com.c6bank.clinicavet.repository.VetPetRepository
import com.c6bank.clinicavet.repository.VetRepository
import com.c6bank.clinicavet.service.VetPetService
import org.springframework.stereotype.Service

@Service
class VetPetServiceImpl(
    private val vetPetRepository: VetPetRepository,
    private val vetRepository: VetRepository,
    private val petRepository: PetRepository
) : VetPetService {

    override fun create(request: VetPetRequest): VetPetResponse {
        val vet = getVetOrThrow(request.vetId)
        val pet = getPetOrThrow(request.petId)

        if (vetPetRepository.existsByVetIdAndPetId(request.vetId, request.petId)) {
            throw ConflictException(Errors.CV7001)
        }

        val vetPet = VetPetModel(vet = vet, pet = pet, notes = request.notes)
        return vetPetRepository.save(vetPet).toResponse()
    }

    override fun findByPet(petId: Int): List<VetPetResponse> =
        vetPetRepository.findByPetId(petId).map { it.toResponse() }

    override fun findByVet(vetId: Int): List<VetPetResponse> =
        vetPetRepository.findByVetId(vetId).map { it.toResponse() }

    override fun delete(id: Int) {
        val vetPet = vetPetRepository.findById(id)
            .orElseThrow { NotFoundException(Errors.CV7002, listOf(id)) }
        vetPetRepository.delete(vetPet)
    }

    private fun getVetOrThrow(id: Int): VetModel =
        vetRepository.findById(id).orElseThrow { NotFoundException(Errors.CV6001, listOf(id)) }

    private fun getPetOrThrow(id: Int): PetModel =
        petRepository.findById(id).orElseThrow { NotFoundException(Errors.CV2001, listOf(id)) }

    private fun VetPetModel.toResponse() = VetPetResponse(
        id = id,
        vetId = vet.id,
        vetName = vet.name,
        petId = pet.id,
        petName = pet.name,
        notes = notes
    )
}
