package com.policypulse.core.repository;

import com.policypulse.core.entity.Policy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.List;

@Repository
public interface PolicyRepository extends JpaRepository<Policy, Long> {
    Policy findByPolicyNumber(String policyNumber);
    List<Policy> findByStatus(String status);
    List<Policy> findByPlanType(String planType);
    
    @Query(value = "SELECT fn_calculate_premium(?1, ?2, ?3, ?4)", nativeQuery = true)
    BigDecimal calculatePremium(String planType, Integer age, BigDecimal sumAssured, Integer termYears);
}