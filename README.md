## 🧠 Deep Dive: Technical Highlights

<details>
<summary><b>📦 Design Patterns (Factory & Strategy)</b> - Click to expand code</summary>

We use the **Strategy Pattern** to calculate premiums differently based on the plan type, and the **Factory Pattern** to instantiate the correct strategy without exposing instantiation logic to the client.

```java
// Strategy Interface
public interface PremiumStrategy {
    BigDecimal calculate(BigDecimal sumAssured, int age);
}

// Concrete Strategy
public class TermPremiumStrategy implements PremiumStrategy {
    @Override
    public BigDecimal calculate(BigDecimal sumAssured, int age) {
        return sumAssured.multiply(BigDecimal.valueOf(0.02)); // 2% logic
    }
}

// Factory
public class PlanFactory {
    public static PremiumStrategy getStrategy(String planType) {
        if ("TERM".equalsIgnoreCase(planType)) return new TermPremiumStrategy();
        throw new IllegalArgumentException("Unknown plan: " + planType);
    }
}
```
</details>

<details>
<summary><b>📊 Data Structures (PriorityQueue for Triage)</b> - Click to expand code</summary>

Claims are triaged using a **Max-Heap (PriorityQueue)** to ensure high-severity claims are always processed first, optimizing operational efficiency.

```java
public class ClaimTriageQueue {
    // Orders by severity descending
    private PriorityQueue<Claim> queue = new PriorityQueue<>(
        Comparator.comparingInt(Claim::getSeverity).reversed()
    );

    public void addClaim(Claim claim) { queue.add(claim); }
    public Claim getNextClaim() { return queue.poll(); } // O(log n) retrieval
}
```
</details>

<details>
<summary><b>🗄️ PL/SQL Integration</b> - Click to expand SQL</summary>

Business logic is pushed down to the database layer for high-performance transactional integrity.

```sql
CREATE OR REPLACE PROCEDURE sp_calculate_premium (
    p_plan_type IN VARCHAR2, p_sum_assured IN NUMBER, 
    p_age IN NUMBER, p_premium OUT NUMBER
) AS
BEGIN
    IF p_plan_type = 'TERM' THEN
        p_premium := p_sum_assured * 0.02;
    ELSE
        p_premium := p_sum_assured * 0.05;
    END IF;
END;
/
```
</details>

---

## 📁 Project Structure

```text
policypulse/
├── backend/                # Core Java / Spring Boot
│   └── src/main/java/com/icici/policypulse/
│       ├── controller/     # REST Endpoints
│       ├── pattern/        # Factory & Strategy Patterns
│       └── ds/             # Data Structures (PriorityQueue)
├── bff/                    # Node.js Express Server
│   ├── server.js           # API Proxy & Static Server
│   └── public/
│       └── index.html      # HTML/CSS/JS + React + AngularJS
├── plsql_procedures.sql    # Database Stored Procedures
└── README.md               # This file
```

---

**Built by Nilesh Srivastav** 
*Demonstrating full lifecycle ownership: Requirements, Design, Development, Testing, and Deployment.*
```

### Why this README will get you the interview:
1. **The Mermaid Diagram:** GitHub renders this as a beautiful, professional flowchart automatically. It shows you understand system architecture.
2. **The JD Mapping Table:** The hiring manager doesn't have to guess if you know AngularJS or PL/SQL. It's mapped directly to their file structure.
3. **The Collapsible Sections (`<details>`):** This makes the README "interactive". It keeps the page clean, but proves you actually wrote the complex Java and SQL code without making the README 10 pages long.
4. **The "Strangler Fig" Narrative:** Mentioning that React and AngularJS are unified via a BFF shows you understand *real-world enterprise migration*, which is exactly what a DevOps/Management Trainee does at a giant like ICICI.



## 🏗️ Interactive Architecture

*Hover over the diagram to see the data flow from the multi-framework frontend down to the database.*

```mermaid
graph TD
    subgraph Frontend ["Frontend (HTML/CSS/JS)"]
        A[Vanilla JS]
        B[React Component]
        C[AngularJS Legacy]
    end

    subgraph BFF ["Backend for Frontend"]
        D[Node.js Express Server]
    end

    subgraph Core ["Core Business Logic"]
        E[Spring Boot REST API]
        F[Design Patterns & Data Structures]
    end

    subgraph Data ["Data Layer"]
        G[(PostgreSQL / PL/SQL)]
    end

    A & B & C -->|HTTP Requests| D
    D -->|Proxy /api/*| E
    E --> F
    E -->|JDBC / JPA| G
```

---
