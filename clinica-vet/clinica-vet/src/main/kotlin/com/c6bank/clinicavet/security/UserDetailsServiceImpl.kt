package com.c6bank.clinicavet.security

import com.c6bank.clinicavet.repository.TutorRepository
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.stereotype.Service

@Service
class UserDetailsServiceImpl(
    private val tutorRepository: TutorRepository
) : UserDetailsService {

    override fun loadUserByUsername(email: String): UserDetails {
        val tutor = tutorRepository.findByEmail(email)
            ?: throw UsernameNotFoundException("Tutor não encontrado com email: $email")
        return UserTutorDetails(tutor)
    }

    fun loadUserById(id: Int): UserTutorDetails {
        val tutor = tutorRepository.findById(id)
            .orElseThrow { UsernameNotFoundException("Tutor não encontrado com id: $id") }
        return UserTutorDetails(tutor)
    }
}
