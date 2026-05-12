package com.c6bank.clinicavet.response

data class ErrorResponse(
    var httpCode: Int,
    var message: String,
    var internalCode: String,
    var errors: List<FieldErrorResponse>? = null
)

data class FieldErrorResponse(
    var field: String,
    var message: String
)
