package com.policypulse.core.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "policies")
public class Policy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "policy_number", nullable = false, unique = true)
    private String policyNumber;
    @Column(name = "holder_name", nullable = false)
    private String holderName;
    @Column(name = "age_at_issue", nullable = false)
    private Integer ageAtIssue;
    @Column(name = "plan_type", nullable = false)
    private String planType;
    @Column(name = "sum_assured", nullable = false)
    private BigDecimal sumAssured;
    @Column(name = "term_years", nullable = false)
    private Integer termYears;
    @Column(name = "annual_premium")
    private BigDecimal annualPremium;
    @Column(name = "status", nullable = false)
    private String status;
    @Column(name = "issued_on", nullable = false)
    private LocalDate issuedOn;
    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    public Long getId() { return id; }
    public String getPolicyNumber() { return policyNumber; }
    public String getHolderName() { return holderName; }
    public Integer getAgeAtIssue() { return ageAtIssue; }
    public String getPlanType() { return planType; }
    public BigDecimal getSumAssured() { return sumAssured; }
    public Integer getTermYears() { return termYears; }
    public BigDecimal getAnnualPremium() { return annualPremium; }
    public String getStatus() { return status; }
    public LocalDate getIssuedOn() { return issuedOn; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setStatus(String status) { this.status = status; }
}
