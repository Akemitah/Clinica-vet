package com.c6bank.clinicavet.security

import com.c6bank.clinicavet.entity.LoginRequest
import com.fasterxml.jackson.databind.ObjectMapper
import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.Authentication
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter

class AuthenticationFilter(
    authenticationManager: AuthenticationManager,
    private val jwtUtil: JwtUtil
) : UsernamePasswordAuthenticationFilter(authenticationManager) {

    override fun attemptAuthentication(request: HttpServletRequest, response: HttpServletResponse): Authentication {
        return runCatching {
            val loginRequest = ObjectMapper().readValue(request.inputStream, LoginRequest::class.java)
            val authToken = UsernamePasswordAuthenticationToken(loginRequest.email, loginRequest.password)
            authenticationManager.authenticate(authToken)
        }.getOrElse {
            throw RuntimeException("Falha ao autenticar usuário", it)
        }
    }

    override fun successfulAuthentication(
        request: HttpServletRequest,
        response: HttpServletResponse,
        chain: FilterChain,
        authResult: Authentication
    ) {
        val id = (authResult.principal as UserTutorDetails).id
        val token = jwtUtil.generateToken(id.toString())
        response.addHeader("Authorization", "Bearer $token")
    }
}
