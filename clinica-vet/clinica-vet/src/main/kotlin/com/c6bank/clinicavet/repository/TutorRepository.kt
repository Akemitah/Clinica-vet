package com.c6bank.clinicavet.repository

import com.c6bank.clinicavet.model.TutorModel
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface TutorRepository : JpaRepository<TutorModel, Int> {
    fun findByEmail(email: String): TutorModel?
    fun findByNameContaining(name: String): List<TutorModel>
    fun countByActiveTrue(): Int
    fun existsByEmail(email: String): Boolean
}
