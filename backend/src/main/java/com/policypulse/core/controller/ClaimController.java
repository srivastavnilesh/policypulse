package com.policypulse.core.controller;

import com.policypulse.core.entity.Claim;
import com.policypulse.core.repository.ClaimRepository;
import org.springframework.dao.DataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/claims")
public class ClaimController {

    private final ClaimRepository claims;
    private final JdbcTemplate jdbc;

    public ClaimController(ClaimRepository claims, JdbcTemplate jdbc) {
        this.claims = claims;
        this.jdbc = jdbc;
    }

    @GetMapping
    public List<Claim> all() { return claims.findAll(); }

    @GetMapping("/triage")
    public List<Map<String, Object>> triage() {
        return jdbc.queryForList(
                "select * from vw_claims_triage order by severity desc, age_hours desc");
    }

    @PostMapping("/{id}/settle")
    public ResponseEntity<?> settle(@PathVariable Long id,
                                    @RequestParam String decision,
                                    @RequestParam BigDecimal payout) {
        try {
            jdbc.update("call sp_settle_claim(?, ?, ?)", id, decision, payout);
            return ResponseEntity.ok(claims.findById(id).orElseThrow());
        } catch (DataAccessException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMostSpecificCause().getMessage()));
        }
    }
}
