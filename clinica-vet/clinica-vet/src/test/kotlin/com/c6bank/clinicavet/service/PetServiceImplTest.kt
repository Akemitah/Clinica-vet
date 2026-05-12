package com.c6bank.clinicavet.service

import com.c6bank.clinicavet.entity.PetRequest
import com.c6bank.clinicavet.enums.Errors
import com.c6bank.clinicavet.enums.PetStatus
import com.c6bank.clinicavet.exception.BadRequestException
import com.c6bank.clinicavet.exception.NotFoundException
import com.c6bank.clinicavet.model.PetModel
import com.c6bank.clinicavet.model.TutorModel
import com.c6bank.clinicavet.repository.PetRepository
import com.c6bank.clinicavet.repository.TutorRepository
import com.c6bank.clinicavet.service.impl.PetServiceImpl
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import java.time.LocalDate
import java.util.*

class PetServiceImplTest {

    private val petRepository = mockk<PetRepository>()
    private val tutorRepository = mockk<TutorRepository>()
    private val petServiceImpl = PetServiceImpl(petRepository, tutorRepository)

    private fun buildTutor(id: Int = 1) = TutorModel(
        id = id, name = "Tutor", email = "t@t.com", password = "pw", phone = "11999"
    )

    private fun buildPet(id: Int = 1, tutorId: Int = 1, status: PetStatus = PetStatus.ACTIVE) = PetModel(
        id = id, name = "Rex", breed = "Labrador", sex = "M",
        birthDate = LocalDate.of(2020, 1, 1), weight = 20.0,
        tutor = buildTutor(tutorId), status = status
    )

    private fun buildRequest(tutorId: Int = 1) = PetRequest(
        name = "Rex", breed = "Labrador", sex = "M",
        birthDate = LocalDate.of(2020, 1, 1), weight = 20.0,
        tutorId = tutorId
    )

    @Test
    fun `should create pet successfully`() {
        val request = buildRequest()
        val fakeTutor = buildTutor()
        val fakePet = buildPet()

        every { tutorRepository.findById(1) } returns Optional.of(fakeTutor)
        every { petRepository.countByTutorId(1) } returns 0
        every { petRepository.save(any()) } returns fakePet

        val result = petServiceImpl.create(request)

        assertEquals(fakePet.name, result.name)
        verify(exactly = 1) { petRepository.save(any()) }
    }

    @Test
    fun `should throw BadRequestException when tutor has 5 or more pets`() {
        val request = buildRequest()

        every { tutorRepository.findById(1) } returns Optional.of(buildTutor())
        every { petRepository.countByTutorId(1) } returns 5

        val ex = assertThrows<BadRequestException> { petServiceImpl.create(request) }
        assertEquals(Errors.CV1001, ex.error)
    }

    @Test
    fun `should throw NotFoundException when tutor not found on pet creation`() {
        val request = buildRequest(tutorId = 99)

        every { tutorRepository.findById(99) } returns Optional.empty()

        val ex = assertThrows<NotFoundException> { petServiceImpl.create(request) }
        assertEquals(Errors.CV1003, ex.error)
    }

    @Test
    fun `should update pet status to INACTIVE`() {
        val fakePet = buildPet(status = PetStatus.ACTIVE)

        every { petRepository.findById(1) } returns Optional.of(fakePet)
        every { petRepository.save(any()) } returns fakePet.copy(status = PetStatus.INACTIVE)

        val result = petServiceImpl.updateStatus(1, PetStatus.INACTIVE)

        assertEquals(PetStatus.INACTIVE, result.status)
    }

    @Test
    fun `should throw NotFoundException when pet not found`() {
        every { petRepository.findById(99) } returns Optional.empty()

        val ex = assertThrows<NotFoundException> { petServiceImpl.findById(99) }
        assertEquals(Errors.CV2001, ex.error)
    }
}
