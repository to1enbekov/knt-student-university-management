package com.kntstudent.university.controller;

import com.kntstudent.university.dto.KntStudentDtos.NumberListRequest;
import com.kntstudent.university.dto.KntStudentDtos.StringRequest;
import com.kntstudent.university.service.KntStudentUtilityService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Live Coding Utilities")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/utility")
public class KntStudentUtilityController {

    private final KntStudentUtilityService utilityService;

    @GetMapping("/factorial")
    public BigInteger factorial(@RequestParam int number) {
        return utilityService.factorial(number);
    }

    @GetMapping("/prime")
    public boolean prime(@RequestParam int number) {
        return utilityService.isPrime(number);
    }

    @GetMapping("/fibonacci")
    public List<Long> fibonacci(@RequestParam int count) {
        return utilityService.fibonacci(count);
    }

    @PostMapping("/reverse")
    public String reverse(@Valid @RequestBody StringRequest request) {
        return utilityService.reverse(request.value());
    }

    @PostMapping("/palindrome")
    public boolean palindrome(@Valid @RequestBody StringRequest request) {
        return utilityService.isPalindrome(request.value());
    }

    @PostMapping("/vowels")
    public long countVowels(@Valid @RequestBody StringRequest request) {
        return utilityService.countVowels(request.value());
    }

    @PostMapping("/sort")
    public List<Integer> sort(@RequestBody NumberListRequest request) {
        return utilityService.sortAscending(request.numbers());
    }

    @PostMapping("/stats")
    public Map<String, BigDecimal> stats(@RequestBody NumberListRequest request) {
        return utilityService.stats(request.numbers());
    }

    @GetMapping("/now")
    public LocalDateTime now() {
        return utilityService.now();
    }
}
