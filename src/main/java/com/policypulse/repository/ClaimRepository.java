package com.policypulse.core.repository;

import com.policypulse.core.entity.Claim;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ClaimRepository extends JpaRepository<Claim, Long> {
    List<Claim> findByStatus(String status);
    List<Claim> findByPolicyId(Long policyId);
    
    @Query(value = "SELECT * FROM vw_claims_triage", nativeQuery = true)
    List<Object[]> findTriageClaims();
}