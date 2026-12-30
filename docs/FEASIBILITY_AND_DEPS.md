# Technical Feasibility & Dependency Evaluation (Forge 1.20.1)

| Component | Role | Status on Forge 1.20.1 | Recommendation |
| --- | --- | --- | --- |
| **Minecraft Forge 47.3.22** | Core mod loader & API | Stable, mature (`pack_format: 15`, Java 17) | Primary target |
| **Valkyrien Skies 2 (VS2)** | Block-ship rigid bodies | Available on Forge 1.20.1; complex internals & frequent mod-compat roadblocks | Use behind an **adapter interface** (`ShipPhysicsEngine`) so gameplay is not locked to VS2 |
| **Jolt Physics (`jolt-jni`)** | Native C++ rigid-body engine via JNI | MIT-licensed JVM bindings (`stephengold/jolt-jni`); requires native binaries + SnapLoader per OS | Strong long-term replacement for VS2; keep optional until cross-platform packaging is verified |
| **Voxy (`neo-voxy-multiversion`)** | Distant terrain LOD & globe horizon | Community Forge 1.20.1 ports exist (usually paired with Embeddium); world-to-globe mapping degrades past ~40k blocks | Treat as **optional client-side renderer integration**, with custom orbital impostor spheres above cutoff |
| **Pure-Java Core** | Orbital math, life support, airlocks, suit telemetry | Zero external deps, unit-testable, deterministic multiplayer sync | Keep as authoritative server-side simulation |

## Non-Negotiable Architecture Rules
1. Keep **physics coordinates in IEEE-754 `double` (`Vec3d`)** using `FloatingOrigin`; convert to `float` only at the render boundary.
2. Never trust client-side telemetry for life support, fuel burn, or engine commands—validate on server via `ModNetwork`.
3. Treat planet transitions as continuous orbital/atmospheric coordinate frames whenever possible, falling back to documented dimension-slot separation only where Minecraft chunk storage requires it.
