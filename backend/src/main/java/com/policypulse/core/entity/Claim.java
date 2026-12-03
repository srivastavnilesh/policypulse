package com.policypulse.core.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "claims")
public class Claim {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "policy_id", nullable = false)
    private Policy policy;
    @Column(name = "claim_type", nullable = false)
    private String claimType;
    @Column(name = "severity", nullable = false)
    private Integer severity;
    @Column(name = "status", nullable = false)
    private String status;
    @Column(name = "registered_at", insertable = false, updatable = false)
    private LocalDateTime registeredAt;
    @Column(name = "decided_at")
    private LocalDateTime decidedAt;
    @Column(name = "payout_amount")
    private BigDecimal payoutAmount;

    public Long getId() { return id; }
    public Long getPolicyId() { return policy == null ? null : policy.getId(); }
    public String getClaimType() { return claimType; }
    public Integer getSeverity() { return severity; }
    public String getStatus() { return status; }
    public LocalDateTime getRegisteredAt() { return registeredAt; }
    public LocalDateTime getDecidedAt() { return decidedAt; }
    public BigDecimal getPayoutAmount() { return payoutAmount; }
}
