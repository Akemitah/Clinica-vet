package com.c6bank.clinicavet.service

import com.c6bank.clinicavet.entity.VetRequest
import com.c6bank.clinicavet.enums.Errors
import com.c6bank.clinicavet.enums.VetSpecialty
import com.c6bank.clinicavet.exception.ConflictException
import com.c6bank.clinicavet.exception.NotFoundException
import com.c6bank.clinicavet.model.VetModel
import com.c6bank.clinicavet.repository.VetRepository
import com.c6bank.clinicavet.service.impl.VetServiceImpl
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import java.util.*

class VetServiceImplTest {

    private val vetRepository = mockk<VetRepository>()
    private val vetServiceImpl = VetServiceImpl(vetRepository)

    private fun buildVet(
        id: Int = 1,
        name: String = "Dr. House",
        crmv: String = "CRMV-SP-001",
        specialty: VetSpecialty = VetSpecialty.CLINICO_GERAL,
        active: Boolean = true
    ) = VetModel(id = id, name = name, crmv = crmv, specialty = specialty, active = active)

    @Test
    fun `should create vet successfully`() {
        val request = VetRequest("Dr. House", "CRMV-SP-001", VetSpecialty.CLINICO_GERAL)
        val fakeVet = buildVet()

        every { vetRepository.existsByCrmv(request.crmv) } returns false
        every { vetRepository.save(any()) } returns fakeVet

        val result = vetServiceImpl.create(request)

        assertEquals(fakeVet.name, result.name)
        assertEquals(fakeVet.crmv, result.crmv)
        verify(exactly = 1) { vetRepository.save(any()) }
    }

    @Test
    fun `should throw ConflictException when CRMV already exists`() {
        val request = VetRequest("Dr. House", "CRMV-SP-001", VetSpecialty.CLINICO_GERAL)

        every { vetRepository.existsByCrmv(request.crmv) } returns true

        val ex = assertThrows<ConflictException> { vetServiceImpl.create(request) }
        assertEquals(Errors.CV6003, ex.error)
        verify(exactly = 0) { vetRepository.save(any()) }
    }

    @Test
    fun `should return all vets when name is null`() {
        val fakeVets = listOf(buildVet(), buildVet(id = 2, name = "Dra. Ana", crmv = "CRMV-SP-002"))

        every { vetRepository.findAll() } returns fakeVets

        val result = vetServiceImpl.findAll(null)

        assertEquals(2, result.size)
        verify(exactly = 1) { vetRepository.findAll() }
    }

    @Test
    fun `should return vets when name is informed`() {
        val name = "House"
        val fakeVets = listOf(buildVet())

        every { vetRepository.findByNameContaining(name) } returns fakeVets

        val result = vetServiceImpl.findAll(name)

        assertEquals(1, result.size)
        verify(exactly = 1) { vetRepository.findByNameContaining(name) }
        verify(exactly = 0) { vetRepository.findAll() }
    }

    @Test
    fun `should throw NotFoundException when vet not found by id`() {
        every { vetRepository.findById(99) } returns Optional.empty()

        val ex = assertThrows<NotFoundException> { vetServiceImpl.findById(99) }
        assertEquals(Errors.CV6001, ex.error)
    }

    @Test
    fun `should deactivate vet on delete`() {
        val fakeVet = buildVet()

        every { vetRepository.findById(1) } returns Optional.of(fakeVet)
        every { vetRepository.save(any()) } returns fakeVet.copy(active = false)

        vetServiceImpl.delete(1)

        verify(exactly = 1) { vetRepository.save(match { !it.active }) }
    }
}
