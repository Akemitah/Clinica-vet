package com.c6bank.clinicavet.service

import com.c6bank.clinicavet.entity.TutorRequest
import com.c6bank.clinicavet.enums.Errors
import com.c6bank.clinicavet.exception.ConflictException
import com.c6bank.clinicavet.exception.NotFoundException
import com.c6bank.clinicavet.model.TutorModel
import com.c6bank.clinicavet.repository.TutorRepository
import com.c6bank.clinicavet.service.impl.TutorServiceImpl
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.springframework.security.crypto.password.PasswordEncoder
import java.util.*

class TutorServiceImplTest {

    private val tutorRepository = mockk<TutorRepository>()
    private val passwordEncoder = mockk<PasswordEncoder>()
    private val tutorServiceImpl = TutorServiceImpl(tutorRepository, passwordEncoder)

    private fun buildTutor(
        id: Int = 1,
        name: String = "Akemi",
        email: String = "akemi@email.com",
        password: String = "senha123",
        phone: String = "11999999999",
        active: Boolean = true
    ) = TutorModel(id = id, name = name, email = email, password = password, phone = phone, active = active)

    private fun buildRequest(
        name: String = "Akemi",
        email: String = "akemi@email.com",
        password: String = "senha123",
        phone: String = "11999999999"
    ) = TutorRequest(name = name, email = email, password = password, phone = phone)

    @Test
    fun `should create tutor and encode password`() {
        val request = buildRequest()
        val fakeTutor = buildTutor()
        val fakeEncoded = "encodedPassword"

        every { tutorRepository.existsByEmail(request.email) } returns false
        every { passwordEncoder.encode(request.password) } returns fakeEncoded
        every { tutorRepository.save(any()) } returns fakeTutor

        val result = tutorServiceImpl.create(request)

        assertEquals(fakeTutor.name, result.name)
        verify(exactly = 1) { passwordEncoder.encode(request.password) }
        verify(exactly = 1) { tutorRepository.save(any()) }
    }

    @Test
    fun `should throw ConflictException when email already exists`() {
        val request = buildRequest()

        every { tutorRepository.existsByEmail(request.email) } returns true

        val ex = assertThrows<ConflictException> { tutorServiceImpl.create(request) }
        assertEquals(Errors.CV1002, ex.error)
    }

    @Test
    fun `should return all tutors when name is null`() {
        val fakeTutors = listOf(buildTutor(), buildTutor(id = 2, name = "Bruno", email = "bruno@email.com"))

        every { tutorRepository.findAll() } returns fakeTutors

        val result = tutorServiceImpl.findAll(null)

        assertEquals(2, result.size)
        verify(exactly = 1) { tutorRepository.findAll() }
        verify(exactly = 0) { tutorRepository.findByNameContaining(any()) }
    }

    @Test
    fun `should return tutors when name is informed`() {
        val name = "Akemi"
        val fakeTutors = listOf(buildTutor(), buildTutor())

        every { tutorRepository.findByNameContaining(name) } returns fakeTutors

        val result = tutorServiceImpl.findAll(name)

        assertEquals(fakeTutors.size, result.size)
        verify(exactly = 0) { tutorRepository.findAll() }
        verify(exactly = 1) { tutorRepository.findByNameContaining(name) }
    }

    @Test
    fun `should return tutor by id`() {
        val id = 1
        val fakeTutor = buildTutor(id = id)

        every { tutorRepository.findById(id) } returns Optional.of(fakeTutor)

        val result = tutorServiceImpl.findById(id)

        assertEquals(id, result.id)
        assertEquals(fakeTutor.name, result.name)
    }

    @Test
    fun `should throw NotFoundException when tutor not found`() {
        val id = 99

        every { tutorRepository.findById(id) } returns Optional.empty()

        val ex = assertThrows<NotFoundException> { tutorServiceImpl.findById(id) }
        assertEquals(Errors.CV1003, ex.error)
    }

    @Test
    fun `should deactivate tutor on delete`() {
        val id = 1
        val fakeTutor = buildTutor(id = id)

        every { tutorRepository.findById(id) } returns Optional.of(fakeTutor)
        every { tutorRepository.save(any()) } returns fakeTutor.copy(active = false)

        tutorServiceImpl.delete(id)

        verify(exactly = 1) { tutorRepository.save(match { !it.active }) }
    }
}
