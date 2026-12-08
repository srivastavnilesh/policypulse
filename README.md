Here is a highly professional, "interactive" README designed specifically to make a recruiter or hiring manager at ICICI instantly see that you match 100% of their JD. 

It uses **GitHub-native interactive features** like Mermaid diagrams, collapsible code sections, and a direct JD-mapping table.

### How to use this:
1. Create a file named `README.md` in the root of your `policypulse` folder.
2. Copy and paste the exact block below into it.
3. Commit and push.

***

```markdown
# PolicyPulse: Full-Stack Life Insurance Operations Platform

[![Java 17](https://img.shields.io/badge/Core_Java-17-orange?logo=openjdk)]() 
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.2-green?logo=spring)]() 
[![Node.js](https://img.shields.io/badge/Node.js-Express-brightgreen?logo=node.js)]() 
[![React](https://img.shields.io/badge/React-18-61DAFB?logo=react)]() 
[![PL/SQL](https://img.shields.io/badge/Database-PL/SQL-4479A1?logo=postgresql)]()

> **A scalable, multi-framework insurance operations platform demonstrating the complete SDLC.** 
> Unifies legacy AngularJS and modern React dashboards behind a Node.js BFF, powered by a Core Java/Spring Boot REST core with PL/SQL integration, Design Patterns, and optimized Data Structures.

---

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

## 🎯 ICICI DevOps JD Skill Mapping

| JD Requirement | Implementation in PolicyPulse | File Location |
| :--- | :--- | :--- |
| **Core Java & Spring Boot** | REST API with JPA, Actuator Health, Validation | `backend/src/main/java/...` |
| **Node JS & JavaScript** | Express BFF proxying API and serving static frontend | `bff/server.js` |
| **React JS** | Interactive Premium Calculator component (Strangler Fig) | `bff/public/index.html` |
| **Angular JS** | Legacy claims triage list (Strangler Fig) | `bff/public/index.html` |
| **HTML, CSS, JS** | Responsive grid dashboard layout | `bff/public/index.html` |
| **Java Design Patterns** | Factory & Strategy patterns for premium calculation | `backend/.../pattern/` |
| **Data Structures** | PriorityQueue for Claim Triage, LRU Cache | `backend/.../ds/` |
| **PL/SQL** | Stored procedures, audit triggers, triage views | `plsql_procedures.sql` |
| **REST** | Standardized JSON API endpoints | `backend/.../controller/` |

---

## 🚀 Quickstart (Run in 3 Commands)

*No Docker required for local development. Uses H2 In-Memory DB for instant boot.*

```bash
# 1. Start the Spring Boot Backend (Port 8080)
cd backend && ./mvnw spring-boot:run

# 2. Start the Node.js BFF (Port 3000) in a new terminal
cd bff && npm install && node server.js

# 3. Open your browser
open http://localhost:3000
```

---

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

**Built by [Your Name]** 
*Demonstrating full lifecycle ownership: Requirements, Design, Development, Testing, and Deployment.*
```

### Why this README will get you the interview:
1. **The Mermaid Diagram:** GitHub renders this as a beautiful, professional flowchart automatically. It shows you understand system architecture.
2. **The JD Mapping Table:** The hiring manager doesn't have to guess if you know AngularJS or PL/SQL. It's mapped directly to their file structure.
3. **The Collapsible Sections (`<details>`):** This makes the README "interactive". It keeps the page clean, but proves you actually wrote the complex Java and SQL code without making the README 10 pages long.
4. **The "Strangler Fig" Narrative:** Mentioning that React and AngularJS are unified via a BFF shows you understand *real-world enterprise migration*, which is exactly what a DevOps/Management Trainee does at a giant like ICICI.
