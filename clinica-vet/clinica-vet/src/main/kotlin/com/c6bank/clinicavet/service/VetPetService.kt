package com.c6bank.clinicavet.service

import com.c6bank.clinicavet.entity.VetPetRequest
import com.c6bank.clinicavet.entity.VetPetResponse

interface VetPetService {
    fun create(request: VetPetRequest): VetPetResponse
    fun findByPet(petId: Int): List<VetPetResponse>
    fun findByVet(vetId: Int): List<VetPetResponse>
    fun delete(id: Int)
}
