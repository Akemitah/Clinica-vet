package com.c6bank.clinicavet.service

import com.c6bank.clinicavet.entity.ReportRequest
import com.c6bank.clinicavet.entity.ReportResponse

interface ReportService {
    fun create(request: ReportRequest): ReportResponse
    fun findAll(): List<ReportResponse>
    fun findByPet(petId: Int): List<ReportResponse>
    fun findByVet(vetId: Int): List<ReportResponse>
    fun delete(key: String)
}
