package com.kntstudent.university.service;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class KntStudentUtilityService {

    @Cacheable(value = "factorials", key = "#n")
    public BigInteger factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Number must be zero or positive");
        }
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }

    public boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public List<Long> fibonacci(int count) {
        if (count < 0 || count > 92) {
            throw new IllegalArgumentException("Count must be between 0 and 92");
        }
        List<Long> result = new ArrayList<>();
        long first = 0;
        long second = 1;
        for (int i = 0; i < count; i++) {
            result.add(first);
            long next = first + second;
            first = second;
            second = next;
        }
        return result;
    }

    public String reverse(String value) {
        return new StringBuilder(value).reverse().toString();
    }

    public boolean isPalindrome(String value) {
        String normalized = value.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
        return normalized.equals(reverse(normalized));
    }

    public long countVowels(String value) {
        return value.toLowerCase().chars()
                .filter(ch -> "aeiou".indexOf(ch) >= 0)
                .count();
    }

    public List<Integer> sortAscending(List<Integer> numbers) {
        return numbers.stream().sorted().toList();
    }

    public Map<String, BigDecimal> stats(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            throw new IllegalArgumentException("Numbers list must not be empty");
        }
        int min = numbers.stream().min(Comparator.naturalOrder()).orElseThrow();
        int max = numbers.stream().max(Comparator.naturalOrder()).orElseThrow();
        int sum = numbers.stream().mapToInt(Integer::intValue).sum();
        BigDecimal average = BigDecimal.valueOf(sum)
                .divide(BigDecimal.valueOf(numbers.size()), 2, RoundingMode.HALF_UP);
        Map<String, BigDecimal> result = new LinkedHashMap<>();
        result.put("min", BigDecimal.valueOf(min));
        result.put("max", BigDecimal.valueOf(max));
        result.put("sum", BigDecimal.valueOf(sum));
        result.put("average", average);
        return result;
    }

    public LocalDateTime now() {
        return LocalDateTime.now();
    }
}
