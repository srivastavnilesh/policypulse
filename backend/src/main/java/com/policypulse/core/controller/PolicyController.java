package com.policypulse.core.controller;

import com.policypulse.core.entity.Policy;
import com.policypulse.core.repository.PolicyRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/policies")
public class PolicyController {

    private final PolicyRepository policies;
    private final JdbcTemplate jdbc;

    public PolicyController(PolicyRepository policies, JdbcTemplate jdbc) {
        this.policies = policies;
        this.jdbc = jdbc;
    }

    @GetMapping
    public List<Policy> all() { return policies.findAll(); }

    @GetMapping("/{id}")
    public Policy byId(@PathVariable Long id) { return policies.findById(id).orElseThrow(); }

    @GetMapping("/status/{status}")
    public List<Policy> byStatus(@PathVariable String status) { return policies.findByStatus(status); }

    @GetMapping("/quote")
    public Map<String, Object> quote(@RequestParam String planType,
                                     @RequestParam int age,
                                     @RequestParam BigDecimal sumAssured,
                                     @RequestParam int termYears) {
        BigDecimal premium = jdbc.queryForObject(
                "select fn_calculate_premium(?, ?, ?, ?)",
                BigDecimal.class, planType, age, sumAssured, termYears);
        return Map.of("plan_type", planType, "age", age,
                "sum_assured", sumAssured, "term_years", termYears,
                "annual_premium", premium);
    }
}
