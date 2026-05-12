package com.c6bank.clinicavet.service

import com.c6bank.clinicavet.entity.VetRequest
import com.c6bank.clinicavet.entity.VetResponse

interface VetService {
    fun create(request: VetRequest): VetResponse
    fun findAll(name: String?): List<VetResponse>
    fun findById(id: Int): VetResponse
    fun update(id: Int, request: VetRequest): VetResponse
    fun delete(id: Int)
}
