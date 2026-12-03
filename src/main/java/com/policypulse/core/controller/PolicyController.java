package com.policypulse.core.controller;

import com.policypulse.core.entity.Policy;
import com.policypulse.core.repository.PolicyRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/policies")
@CrossOrigin(origins = "*")
public class PolicyController {

    private final PolicyRepository policyRepository;

    public PolicyController(PolicyRepository policyRepository) {
        this.policyRepository = policyRepository;
    }

    @GetMapping
    public List<Policy> getAllPolicies() {
        return policyRepository.findAll();
    }

    @GetMapping("/{id}")
    public Policy getPolicyById(@PathVariable Long id) {
        return policyRepository.findById(id).orElseThrow(() -> 
            new RuntimeException("Policy not found with id: " + id));
    }

    @GetMapping("/search")
    public Policy getPolicyByNumber(@RequestParam String policyNumber) {
        return policyRepository.findByPolicyNumber(policyNumber);
    }

    @GetMapping("/status/{status}")
    public List<Policy> getPoliciesByStatus(@PathVariable String status) {
        return policyRepository.findByStatus(status);
    }
}