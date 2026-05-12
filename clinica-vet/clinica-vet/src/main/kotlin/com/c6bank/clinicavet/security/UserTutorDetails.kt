package com.c6bank.clinicavet.security

import com.c6bank.clinicavet.model.TutorModel
import org.springframework.security.core.GrantedAuthority
import org.springframework.security.core.userdetails.UserDetails

class UserTutorDetails(val tutor: TutorModel) : UserDetails {
    val id: Int? = tutor.id

    override fun getAuthorities(): Collection<GrantedAuthority> = emptyList()
    override fun getPassword(): String = tutor.password
    override fun getUsername(): String = tutor.email
    override fun isAccountNonExpired(): Boolean = true
    override fun isAccountNonLocked(): Boolean = true
    override fun isCredentialsNonExpired(): Boolean = true
    override fun isEnabled(): Boolean = tutor.active
}
