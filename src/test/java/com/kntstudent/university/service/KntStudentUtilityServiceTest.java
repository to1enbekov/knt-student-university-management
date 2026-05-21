package com.kntstudent.university.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigInteger;
import java.util.List;
import org.junit.jupiter.api.Test;

class KntStudentUtilityServiceTest {

    private final KntStudentUtilityService utilityService = new KntStudentUtilityService();

    @Test
    void factorialReturnsExpectedValue() {
        assertThat(utilityService.factorial(5)).isEqualTo(BigInteger.valueOf(120));
    }

    @Test
    void primeChecksPrimeAndNonPrimeNumbers() {
        assertThat(utilityService.isPrime(17)).isTrue();
        assertThat(utilityService.isPrime(21)).isFalse();
    }

    @Test
    void fibonacciReturnsSequence() {
        assertThat(utilityService.fibonacci(7)).containsExactly(0L, 1L, 1L, 2L, 3L, 5L, 8L);
    }

    @Test
    void palindromeIgnoresSpacesAndCase() {
        assertThat(utilityService.isPalindrome("Never odd or even")).isTrue();
    }

    @Test
    void statsRejectsEmptyList() {
        assertThatThrownBy(() -> utilityService.stats(List.of()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("must not be empty");
    }
}
