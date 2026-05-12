package com.c6bank.clinicavet.repository

import com.c6bank.clinicavet.model.ReportModel
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ReportRepository : JpaRepository<ReportModel, String> {
    fun existsByKey(key: String): Boolean
    fun findByPetId(petId: Int): List<ReportModel>
    fun findByVetId(vetId: Int): List<ReportModel>
}
