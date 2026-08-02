package com.jjx51.workshoptesting.domain

sealed interface EmailValidationResult {
    data object Valid : EmailValidationResult
    data object Empty : EmailValidationResult
    data object TooLong : EmailValidationResult
    data object InvalidFormat : EmailValidationResult
}

object EmailValidator {
    const val MAX_EMAIL_LENGTH = 35
    private val EMAIL_REGEX = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$".toRegex()

    fun validate(email: String): EmailValidationResult {
        return when {
            email.isBlank() -> EmailValidationResult.Empty
            email.length > MAX_EMAIL_LENGTH -> EmailValidationResult.TooLong
            !email.matches(EMAIL_REGEX) -> EmailValidationResult.InvalidFormat
            else -> EmailValidationResult.Valid
        }
    }
}
