package com.c6bank.clinicavet.repository

import com.c6bank.clinicavet.enums.PetStatus
import com.c6bank.clinicavet.model.PetModel
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface PetRepository : JpaRepository<PetModel, Int> {
    fun countByTutorId(tutorId: Int): Int
    fun findByNameContaining(name: String): List<PetModel>
    fun findByStatus(status: PetStatus): List<PetModel>
    fun findByTutorId(tutorId: Int): List<PetModel>
}
