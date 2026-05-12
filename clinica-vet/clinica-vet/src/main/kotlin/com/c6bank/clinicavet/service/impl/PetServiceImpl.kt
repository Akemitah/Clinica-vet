package com.c6bank.clinicavet.service.impl

import com.c6bank.clinicavet.entity.PetRequest
import com.c6bank.clinicavet.entity.PetResponse
import com.c6bank.clinicavet.enums.Errors
import com.c6bank.clinicavet.enums.PetStatus
import com.c6bank.clinicavet.exception.BadRequestException
import com.c6bank.clinicavet.exception.NotFoundException
import com.c6bank.clinicavet.model.PetModel
import com.c6bank.clinicavet.model.TutorModel
import com.c6bank.clinicavet.repository.PetRepository
import com.c6bank.clinicavet.repository.TutorRepository
import com.c6bank.clinicavet.service.PetService
import org.springframework.stereotype.Service

@Service
class PetServiceImpl(
    private val petRepository: PetRepository,
    private val tutorRepository: TutorRepository
) : PetService {

    override fun create(request: PetRequest): PetResponse {
        val tutor = getTutorOrThrow(request.tutorId)
        if (petRepository.countByTutorId(request.tutorId) >= 5) {
            throw BadRequestException(Errors.CV1001)
        }
        val pet = PetModel(
            name = request.name,
            breed = request.breed,
            sex = request.sex,
            birthDate = request.birthDate,
            weight = request.weight,
            microchip = request.microchip,
            observations = request.observations,
            tutor = tutor
        )
        return petRepository.save(pet).toResponse()
    }

    override fun findAll(name: String?): List<PetResponse> {
        return if (name != null) {
            petRepository.findByNameContaining(name).map { it.toResponse() }
        } else {
            petRepository.findAll().map { it.toResponse() }
        }
    }

    override fun findById(id: Int): PetResponse =
        getPetOrThrow(id).toResponse()

    override fun findByTutor(tutorId: Int): List<PetResponse> =
        petRepository.findByTutorId(tutorId).map { it.toResponse() }

    override fun updateStatus(id: Int, status: PetStatus): PetResponse {
        val pet = getPetOrThrow(id)
        pet.status = status
        return petRepository.save(pet).toResponse()
    }

    override fun update(id: Int, request: PetRequest): PetResponse {
        val pet = getPetOrThrow(id)
        val tutor = getTutorOrThrow(request.tutorId)
        pet.apply {
            name = request.name
            breed = request.breed
            sex = request.sex
            birthDate = request.birthDate
            weight = request.weight
            microchip = request.microchip
            observations = request.observations
            this.tutor = tutor
        }
        return petRepository.save(pet).toResponse()
    }

    override fun delete(id: Int) {
        val pet = getPetOrThrow(id)
        pet.status = PetStatus.INACTIVE
        petRepository.save(pet)
    }

    private fun getPetOrThrow(id: Int): PetModel =
        petRepository.findById(id).orElseThrow { NotFoundException(Errors.CV2001, listOf(id)) }

    private fun getTutorOrThrow(id: Int): TutorModel =
        tutorRepository.findById(id).orElseThrow { NotFoundException(Errors.CV1003, listOf(id)) }

    private fun PetModel.toResponse() = PetResponse(
        id = id, name = name, breed = breed, sex = sex,
        birthDate = birthDate, weight = weight, microchip = microchip,
        status = status, observations = observations, tutorId = tutor.id
    )
}
