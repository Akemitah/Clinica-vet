package com.c6bank.clinicavet.service

import com.c6bank.clinicavet.entity.TutorRequest
import com.c6bank.clinicavet.entity.TutorResponse

interface TutorService {
    fun create(request: TutorRequest): TutorResponse
    fun findAll(name: String?): List<TutorResponse>
    fun findById(id: Int): TutorResponse
    fun update(id: Int, request: TutorRequest): TutorResponse
    fun delete(id: Int)
}
