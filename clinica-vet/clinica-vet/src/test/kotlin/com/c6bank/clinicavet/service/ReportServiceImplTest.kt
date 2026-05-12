package com.c6bank.clinicavet.service

import com.c6bank.clinicavet.entity.ReportRequest
import com.c6bank.clinicavet.enums.Errors
import com.c6bank.clinicavet.enums.PetStatus
import com.c6bank.clinicavet.enums.VetSpecialty
import com.c6bank.clinicavet.exception.ConflictException
import com.c6bank.clinicavet.model.PetModel
import com.c6bank.clinicavet.model.ReportModel
import com.c6bank.clinicavet.model.TutorModel
import com.c6bank.clinicavet.model.VetModel
import com.c6bank.clinicavet.repository.PetRepository
import com.c6bank.clinicavet.repository.ReportRepository
import com.c6bank.clinicavet.repository.VetRepository
import com.c6bank.clinicavet.service.impl.ReportServiceImpl
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import java.time.LocalDate
import java.util.*

class ReportServiceImplTest {

    private val reportRepository = mockk<ReportRepository>()
    private val petRepository = mockk<PetRepository>()
    private val vetRepository = mockk<VetRepository>()
    private val reportServiceImpl = ReportServiceImpl(reportRepository, petRepository, vetRepository)

    private fun buildTutor() = TutorModel(id = 1, name = "Tutor", email = "t@t.com", password = "pw", phone = "11")
    private fun buildPet() = PetModel(
        id = 1, name = "Rex", breed = "Lab", sex = "M",
        birthDate = LocalDate.now(), weight = 10.0, tutor = buildTutor(), status = PetStatus.ACTIVE
    )
    private fun buildVet() = VetModel(id = 1, name = "Dr. House", crmv = "CRMV001", specialty = VetSpecialty.CLINICO_GERAL)
    private fun buildReport(key: String = "RPT-001") = ReportModel(
        key = key, pet = buildPet(), vet = buildVet(), description = "Consulta de rotina"
    )

    @Test
    fun `should create report successfully`() {
        val request = ReportRequest("RPT-001", 1, 1, "Consulta de rotina")

        every { reportRepository.existsByKey("RPT-001") } returns false
        every { petRepository.findById(1) } returns Optional.of(buildPet())
        every { vetRepository.findById(1) } returns Optional.of(buildVet())
        every { reportRepository.save(any()) } returns buildReport()

        val result = reportServiceImpl.create(request)

        assertEquals("RPT-001", result.key)
        verify(exactly = 1) { reportRepository.save(any()) }
    }

    @Test
    fun `should throw ConflictException when key already exists`() {
        val request = ReportRequest("RPT-001", 1, 1, "Descricao")

        every { reportRepository.existsByKey("RPT-001") } returns true

        val ex = assertThrows<ConflictException> { reportServiceImpl.create(request) }
        assertEquals(Errors.CV5001, ex.error)
        verify(exactly = 0) { reportRepository.save(any()) }
    }

    @Test
    fun `should return all reports`() {
        val fakeReports = listOf(buildReport("RPT-001"), buildReport("RPT-002"))

        every { reportRepository.findAll() } returns fakeReports

        val result = reportServiceImpl.findAll()

        assertEquals(2, result.size)
    }

    @Test
    fun `should return reports by pet`() {
        every { reportRepository.findByPetId(1) } returns listOf(buildReport())

        val result = reportServiceImpl.findByPet(1)

        assertEquals(1, result.size)
        assertEquals("Rex", result[0].petName)
    }
}
