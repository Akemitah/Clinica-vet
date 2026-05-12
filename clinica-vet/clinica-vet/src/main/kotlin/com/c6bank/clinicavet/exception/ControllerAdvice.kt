package com.c6bank.clinicavet.exception

import com.c6bank.clinicavet.response.ErrorResponse
import com.c6bank.clinicavet.response.FieldErrorResponse
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler

@ControllerAdvice
class ControllerAdvice {

    @ExceptionHandler(NotFoundException::class)
    fun handleNotFoundException(ex: NotFoundException): ResponseEntity<ErrorResponse> {
        return ResponseEntity(
            ErrorResponse(
                httpCode = HttpStatus.NOT_FOUND.value(),
                message = ex.message ?: "Not found",
                internalCode = ex.error.code
            ),
            HttpStatus.NOT_FOUND
        )
    }

    @ExceptionHandler(BadRequestException::class)
    fun handleBadRequestException(ex: BadRequestException): ResponseEntity<ErrorResponse> {
        return ResponseEntity(
            ErrorResponse(
                httpCode = HttpStatus.BAD_REQUEST.value(),
                message = ex.message ?: "Bad request",
                internalCode = ex.error.code
            ),
            HttpStatus.BAD_REQUEST
        )
    }

    @ExceptionHandler(ConflictException::class)
    fun handleConflictException(ex: ConflictException): ResponseEntity<ErrorResponse> {
        return ResponseEntity(
            ErrorResponse(
                httpCode = HttpStatus.CONFLICT.value(),
                message = ex.message ?: "Conflict",
                internalCode = ex.error.code
            ),
            HttpStatus.CONFLICT
        )
    }

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidationException(ex: MethodArgumentNotValidException): ResponseEntity<ErrorResponse> {
        val errors = ex.bindingResult.fieldErrors.map {
            FieldErrorResponse(field = it.field, message = it.defaultMessage ?: "Invalid value")
        }
        return ResponseEntity(
            ErrorResponse(
                httpCode = HttpStatus.UNPROCESSABLE_ENTITY.value(),
                message = "Validation error",
                internalCode = "CV-0000",
                errors = errors
            ),
            HttpStatus.UNPROCESSABLE_ENTITY
        )
    }
}
