package com.c6bank.clinicavet.exception

import com.c6bank.clinicavet.enums.Errors

data class NotFoundException(
    val error: Errors,
    val params: List<Any> = emptyList()
) : RuntimeException(error.message.format(*params.toTypedArray()))

data class BadRequestException(
    val error: Errors,
    val params: List<Any> = emptyList()
) : RuntimeException(error.message.format(*params.toTypedArray()))

data class ConflictException(
    val error: Errors,
    val params: List<Any> = emptyList()
) : RuntimeException(error.message.format(*params.toTypedArray()))

class AuthenticationException(message: String) : RuntimeException(message)
