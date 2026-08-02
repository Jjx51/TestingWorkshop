package com.jjx51.workshoptesting.domain

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class EmailValidatorTruthTest {

    @Test
    fun givenEmptyEmail_whenValidate_thenReturnsEmptyError() {
        // Given
        val email = ""

        // When
        val result = EmailValidator.validate(email)

        // Then
        assertThat(result).isEqualTo(EmailValidationResult.Empty)
    }

    @Test
    fun givenBlankEmailWithSpaces_whenValidate_thenReturnsEmptyError() {
        // Given
        val email = "   "

        // When
        val result = EmailValidator.validate(email)

        // Then
        assertThat(result).isEqualTo(EmailValidationResult.Empty)
    }

    @Test
    fun givenEmailExceedingMaxLength_whenValidate_thenReturnsTooLongError() {
        // Given
        val email = "user_with_email_too_large@domain.com"

        // When
        val result = EmailValidator.validate(email)

        // Then
        assertThat(result).isEqualTo(EmailValidationResult.TooLong)
    }

    @Test
    fun givenEmailWithoutAtSymbol_whenValidate_thenReturnsInvalidFormatError() {
        // Given
        val email = "usuariodomain.com"

        // When
        val result = EmailValidator.validate(email)

        // Then
        assertThat(result).isEqualTo(EmailValidationResult.InvalidFormat)
    }

    @Test
    fun givenEmailWithoutDomain_whenValidate_thenReturnsInvalidFormatError() {
        // Given
        val email = "usuario@"

        // When
        val result = EmailValidator.validate(email)

        // Then
        assertThat(result).isEqualTo(EmailValidationResult.InvalidFormat)
    }

    @Test
    fun givenValidEmail_whenValidate_thenReturnsValid() {
        // Given
        val email = "alumno@workshop.com"

        // When
        val result = EmailValidator.validate(email)

        // Then
        assertThat(result).isEqualTo(EmailValidationResult.Valid)
    }
}
