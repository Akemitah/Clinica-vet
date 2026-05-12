package com.c6bank.clinicavet.service.impl

import com.c6bank.clinicavet.entity.TutorRequest
import com.c6bank.clinicavet.entity.TutorResponse
import com.c6bank.clinicavet.enums.Errors
import com.c6bank.clinicavet.exception.ConflictException
import com.c6bank.clinicavet.exception.NotFoundException
import com.c6bank.clinicavet.model.TutorModel
import com.c6bank.clinicavet.repository.TutorRepository
import com.c6bank.clinicavet.service.TutorService
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service

@Service
class TutorServiceImpl(
    private val tutorRepository: TutorRepository,
    private val passwordEncoder: PasswordEncoder
) : TutorService {

    override fun create(request: TutorRequest): TutorResponse {
        if (tutorRepository.existsByEmail(request.email)) {
            throw ConflictException(Errors.CV1002)
        }
        val tutor = TutorModel(
            name = request.name,
            email = request.email,
            password = passwordEncoder.encode(request.password),
            phone = request.phone
        )
        return tutorRepository.save(tutor).toResponse()
    }

    override fun findAll(name: String?): List<TutorResponse> {
        return if (name != null) {
            tutorRepository.findByNameContaining(name).map { it.toResponse() }
        } else {
            tutorRepository.findAll().map { it.toResponse() }
        }
    }

    override fun findById(id: Int): TutorResponse {
        return getTutorOrThrow(id).toResponse()
    }

    override fun update(id: Int, request: TutorRequest): TutorResponse {
        val tutor = getTutorOrThrow(id)
        tutor.name = request.name
        tutor.email = request.email
        tutor.password = passwordEncoder.encode(request.password)
        tutor.phone = request.phone
        return tutorRepository.save(tutor).toResponse()
    }

    override fun delete(id: Int) {
        val tutor = getTutorOrThrow(id)
        tutor.active = false
        tutorRepository.save(tutor)
    }

    private fun getTutorOrThrow(id: Int): TutorModel =
        tutorRepository.findById(id).orElseThrow { NotFoundException(Errors.CV1003, listOf(id)) }

    private fun TutorModel.toResponse() = TutorResponse(
        id = id, name = name, email = email, phone = phone, active = active
    )
}
