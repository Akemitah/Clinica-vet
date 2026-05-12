package com.c6bank.clinicavet.repository

import com.c6bank.clinicavet.model.VetPetModel
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface VetPetRepository : JpaRepository<VetPetModel, Int> {
    fun existsByVetIdAndPetId(vetId: Int, petId: Int): Boolean
    fun findByPetId(petId: Int): List<VetPetModel>
    fun findByVetId(vetId: Int): List<VetPetModel>
}
