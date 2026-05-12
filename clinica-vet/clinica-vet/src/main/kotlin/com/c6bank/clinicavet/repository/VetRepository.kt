package com.c6bank.clinicavet.repository

import com.c6bank.clinicavet.enums.VetSpecialty
import com.c6bank.clinicavet.model.VetModel
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface VetRepository : JpaRepository<VetModel, Int> {
    fun existsByCrmv(crmv: String): Boolean
    fun findByCrmv(crmv: String): VetModel?
    fun findBySpecialtyAndActiveTrue(specialty: VetSpecialty): List<VetModel>
    fun findByNameContaining(name: String): List<VetModel>
}
