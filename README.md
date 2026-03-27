# Ocean Explorer

A production-grade Java API for controlling a remotely operated ocean exploration probe on a 2D grid. Built for a senior engineering assessment at NatWest/RBS.

---

## Architecture

```
┌──────────────────────────────────────────────┐
│         adapter/web  (Spring Boot REST)       │
│   ProbeController  ←  NavigationRequest       │
│   GlobalExceptionHandler                      │
│         ↓  maps to domain objects             │
├──────────────────────────────────────────────┤
│         application layer                    │
│   ProbeService  →  CommandProcessor          │
│         ↓  orchestrates                      │
├──────────────────────────────────────────────┤
│         domain layer  (Pure Java)            │
│   Probe  ·  Grid  ·  Direction  ·  Position  │
│   ← NO framework dependency whatsoever →     │
└──────────────────────────────────────────────┘
         ↑  Hexagonal Architecture (Ports & Adapters)
```

**Design Patterns:**
| Pattern | Where Used | Why |
|---|---|---|
| DDD / Aggregate Root | `Probe` owns its state | Domain integrity |
| Command Pattern | `F/B/L/R` commands as classes | Open/Closed Principle |
| Factory Pattern | `CommandFactory` | Decouples mapping from execution |
| Hexagonal Architecture | REST adapter wraps domain | Testability, replaceability |
| Immutable Value Object | `Position`, `ProbeResult` | Thread safety, no mutation bugs |

---

## Project Structure

```
com.oceanexplorer
├── OceanExplorerApplication.java
├── domain/
│   ├── model/
│   │   ├── Position.java          ← Immutable value object (x, y)
│   │   ├── Direction.java         ← Enum: rotation + movement math
│   │   ├── Grid.java              ← Boundaries + obstacle tracking
│   │   └── Probe.java             ← Aggregate root, owns all state
│   └── exception/
│       ├── InvalidCommandException.java
│       └── InvalidStartingPositionException.java
├── command/
│   ├── Command.java               ← Interface: execute(Probe)
│   ├── MoveForwardCommand.java
│   ├── MoveBackwardCommand.java
│   ├── TurnLeftCommand.java
│   ├── TurnRightCommand.java
│   └── CommandFactory.java        ← Maps 'F'/'B'/'L'/'R' → Command
├── application/
│   ├── CommandProcessor.java      ← Iterates commands, delegates to domain
│   ├── ProbeConfig.java           ← Immutable mission input
│   ├── ProbeResult.java           ← Immutable mission output
│   └── ProbeService.java          ← Single application facade
├── adapter/
│   ├── web/
│   │   ├── ProbeController.java         ← POST /api/v1/probes/navigate
│   │   ├── GlobalExceptionHandler.java  ← @ControllerAdvice, proper HTTP codes
│   │   └── dto/
│   │       ├── NavigationRequest.java
│   │       └── NavigationResponse.java
│   └── audit/
│       └── AuditLogger.java             ← Timestamped mission log
└── util/
    └── PathPrinter.java
```

---

## Design Decisions & Trade-offs

### Why Command Pattern over switch/if-else?
A switch statement violates the Open/Closed Principle — adding a new command ('S' for Scan) requires modifying existing code. With the Command Pattern, adding a new command = one new class + one line in `CommandFactory`. Zero modifications to existing logic.

### Why is `Position` final and immutable?
`Position` is a **Value Object** — equality is defined entirely by its coordinates. Making it immutable means it's safe to use as a `HashSet`/`HashMap` key (hashCode never changes), safe to share across threads, and eliminates an entire class of accidental mutation bugs.

### Why does `Direction` encode movement?
The direction enum owns its `dx/dy` deltas. This means `NORTH.moveForward(position)` encapsulates all movement logic inside the enum itself — no external switch on direction ever needed. The rotation math `(ordinal ± 1) % 4` handles wrap-around cleanly for all four directions.

### Why "silently ignore" invalid moves?
The requirement says invalid moves should be silently ignored. This is the right domain decision — a physical probe shouldn't crash when it hits a wall, it should stay put and await the next command. Fail-fast exceptions are reserved for truly invalid *configuration* (invalid start position, unrecognised command character).

### Trade-offs
| Decision | Benefit | Trade-off |
|---|---|---|
| In-memory `AuditLogger` | Simple, fast | Lost on restart — use a DB in production |
| Stateless REST API | Horizontally scalable | Probe state not persisted between requests |
| `ProbeService` creates `Grid`/`Probe` per call | Stateless, thread-safe | Slight overhead per request |

---

## Assumptions

- Grid is a Cartesian system — `(0,0)` is bottom-left. `NORTH` increments Y, `EAST` increments X.
- Grid `width`/`height` are exclusive upper bounds (width 5 → max valid X is 4).
- Obstacles are defined at mission start and are static.
- Commands are case-insensitive (`f` treated same as `F`).

---

## Edge Cases Handled

| Case | Behaviour |
|---|---|
| Move out of bounds | Silently ignored — probe stays |
| Move into obstacle | Silently ignored — probe stays |
| Invalid starting position | `422 Unprocessable Entity` with error body |
| Invalid command character | `400 Bad Request` with error body |
| Empty or null command string | No-op — probe stays at start |
| Revisiting a position | Recorded again in path (backtracking) |
| Invalid direction value | `400 Bad Request` from `IllegalArgumentException` |

---

## Non-Functional Considerations

| Concern | Approach |
|---|---|
| **Scalability** | Stateless REST API → horizontally scalable behind a load balancer |
| **Extensibility** | Command Pattern → new commands require zero modification of existing code |
| **Observability** | `AuditLogger` records every mission; SLF4J structured logging throughout |
| **Performance** | O(n) command processing where n = command string length |
| **Thread Safety** | Stateless service layer; domain objects created per request |
| **API Versioning** | `/api/v1/` prefix allows non-breaking `/api/v2/` in future |

---

## How to Build & Run

```powershell
# Run all 36 tests
.\apache-maven-3.9.6\bin\mvn.cmd test

# Start the Spring Boot server
.\apache-maven-3.9.6\bin\mvn.cmd spring-boot:run "-Dspring-boot.run.arguments=--server.port=9090"
```

---

## REST API

### POST /api/v1/probes/navigate

```json
// Request
{
  "startX": 0, "startY": 0,
  "startDirection": "NORTH",
  "gridWidth": 5, "gridHeight": 5,
  "obstacles": [[2, 2]],
  "commands": "FFRFF"
}

// Response 200 OK
{
  "finalX": 1, "finalY": 2,
  "finalDirection": "EAST",
  "path": [[0,0],[0,1],[0,2],[1,2]]
}

// Response 400 Bad Request (invalid command)
{
  "timestamp": "2026-03-27T23:15:00",
  "status": 400,
  "error": "INVALID_COMMAND",
  "message": "Unrecognized command character: 'X'"
}
```

### GET /api/v1/probes/audit
Returns timestamped log of all probe missions since server start.

```powershell
# PowerShell test commands
Invoke-WebRequest -Uri "http://localhost:9090/api/v1/probes/navigate" `
  -Method POST -ContentType "application/json" `
  -Body '{"startX":0,"startY":0,"startDirection":"NORTH","gridWidth":5,"gridHeight":5,"obstacles":[[2,2]],"commands":"FFRFF"}' `
  | Select-Object -ExpandProperty Content

Invoke-WebRequest -Uri "http://localhost:9090/api/v1/probes/audit" `
  | Select-Object -ExpandProperty Content
```

---

## Test Results

```
[INFO] Tests run: 36, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

| Test Class | Tests | Covers |
|---|---|---|
| `PositionTest` | 3 | Translate, equals, hashCode |
| `DirectionTest` | 4 | Turn left/right, move forward/backward |
| `GridTest` | 5 | Bounds checking, obstacle detection |
| `ProbeTest` | 8 | Movement, boundary + obstacle rejection, turning |
| `CommandFactoryTest` | 4 | All 4 commands, invalid input |
| `CommandProcessorTest` | 4 | Full sequences, null/empty handling |
| `ProbeIntegrationTest` | 5 | End-to-end scenarios |
| `ProbeControllerTest` | 3 | HTTP 200/400, JSON assertions |

---

## Future Improvements

- **Persistence:** Swap `AuditLogger` for Spring Data JPA + PostgreSQL event store
- **Authentication:** Spring Security + JWT — restrict API to authorised operators
- **Input Validation:** `@Valid` + Bean Validation on `NavigationRequest`
- **Multi-probe + Collision Detection:** Grid manages multiple probes; collision throws `CollisionException`
- **Async Processing:** Java 21 Virtual Threads (Loom) for concurrent probe missions

---

## AI Usage

> ⚠️ This README was AI-generated.

I used AI as a pair-programming assistant to:
- Explore design approaches (Command Pattern vs switch-case) and validate trade-offs
- Identify edge cases and stress-test boundary conditions
- Scaffold boilerplate (getters, equals/hashCode, test setup)

I iteratively guided the AI by:
- Asking for multiple design options before committing to one
- Rejecting tightly-coupled designs (e.g., probe knowing about HTTP)
- Enforcing DDD and Hexagonal Architecture boundaries
- Reviewing and adapting all generated code against the problem requirements

All final design decisions, architectural choices, and domain logic were reviewed, understood, and adapted manually.
