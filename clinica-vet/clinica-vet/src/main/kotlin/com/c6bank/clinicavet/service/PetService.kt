package com.c6bank.clinicavet.service

import com.c6bank.clinicavet.entity.PetRequest
import com.c6bank.clinicavet.entity.PetResponse
import com.c6bank.clinicavet.enums.PetStatus

interface PetService {
    fun create(request: PetRequest): PetResponse
    fun findAll(name: String?): List<PetResponse>
    fun findById(id: Int): PetResponse
    fun findByTutor(tutorId: Int): List<PetResponse>
    fun updateStatus(id: Int, status: PetStatus): PetResponse
    fun update(id: Int, request: PetRequest): PetResponse
    fun delete(id: Int)
}
