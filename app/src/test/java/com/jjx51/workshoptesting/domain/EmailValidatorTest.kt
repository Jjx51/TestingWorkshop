package com.jjx51.workshoptesting.domain

import org.junit.Assert.assertEquals
import org.junit.Test

class EmailValidatorTest {

    @Test
    fun givenEmptyEmail_whenValidate_thenReturnsEmptyError() {
        // Given
        val email = ""

        // When
        val result = EmailValidator.validate(email)

        // Then
        assertEquals(EmailValidationResult.Empty, result)
    }

    @Test
    fun givenBlankEmailWithSpaces_whenValidate_thenReturnsEmptyError() {
        // Given
        val email = "   "

        // When
        val result = EmailValidator.validate(email)

        // Then
        assertEquals(EmailValidationResult.Empty, result)
    }

    @Test
    fun givenEmailExceedingMaxLength_whenValidate_thenReturnsTooLongError() {
        // Given
        val email = "user_with_email_too_large@domain.com"

        // When
        val result = EmailValidator.validate(email)

        // Then
        assertEquals(EmailValidationResult.TooLong, result)
    }

    @Test
    fun givenEmailWithoutAtSymbol_whenValidate_thenReturnsInvalidFormatError() {
        // Given
        val email = "usuariodomain.com"

        // When
        val result = EmailValidator.validate(email)

        // Then
        assertEquals(EmailValidationResult.InvalidFormat, result)
    }

    @Test
    fun givenEmailWithoutDomain_whenValidate_thenReturnsInvalidFormatError() {
        // Given
        val email = "usuario@"

        // When
        val result = EmailValidator.validate(email)

        // Then
        assertEquals(EmailValidationResult.InvalidFormat, result)
    }

    @Test
    fun givenValidEmail_whenValidate_thenReturnsValid() {
        // Given
        val email = "alumno@workshop.com"

        // When
        val result = EmailValidator.validate(email)

        // Then
        assertEquals(EmailValidationResult.Valid, result)
    }
}
