# Graph Report - tic-tac-toe  (2026-12-28)

## Corpus Check
- Corpus is ~5,544 words - fits in a single context window. You may not need a graph.

## Summary
- 108 nodes · 157 edges · 12 communities (3 shown, 9 thin omitted)
- Extraction: 98% EXTRACTED · 2% INFERRED · 0% AMBIGUOUS · INFERRED: 3 edges (avg confidence: 0.95)
- Token cost: 0 separately metered input/output tokens; inline host-session token usage was not available.
- Coverage: Graphify flagged parser errors in `core/build.gradle` and `lwjgl3/build.gradle`; neither yielded Gradle symbols. `build.gradle`, `lwjgl3/nativeimage.gradle`, and `settings.gradle` yielded file nodes but no symbols.
- Graph health: 32 raw edges referenced endpoints absent from the extracted node list; four edges collapsed in the undirected export. No missing endpoint fields or self-loops were reported.

## Community Hubs (Navigation)
- Board and Menu Flow
- UI Drawing and Widgets
- Build and Packaging
- Application Lifecycle and Skin
- Desktop Launcher and Icons
- JVM Startup Checks
- White Image Asset

## God Nodes (most connected - your core abstractions)
1. `main` - 9 edges
2. `Board` - 8 edges
3. `Button` - 8 edges
4. `WelcomeMenu` - 8 edges
5. `StartupHelper` - 8 edges
6. `Lwjgl3Launcher` - 4 edges
7. `LWJGL3 desktop module` - 4 edges
8. `ClickListener` - 2 edges
9. `SkinFactory` - 2 edges
10. `ClickListener` - 2 edges

## Surprising Connections (you probably didn't know these)
- `libGDX` --conceptually_related_to--> `libGDX Wordmark`  [INFERRED]
  README.md → assets/libgdx.png
- `main` --references--> `WelcomeMenu`  [EXTRACTED]
  core/src/main/java/com/catbiologymc/games/tictactoe/main.java → core/src/main/java/com/catbiologymc/games/tictactoe/WelcomeMenu.java
- `Packaging Rocket Icon` --semantically_similar_to--> `Rocket Window Icon (128 px)`  [EXTRACTED] [semantically similar]
  lwjgl3/icons/logo.png → lwjgl3/src/main/resources/libgdx128.png

## Import Cycles
- None detected.

## Communities (12 total, 9 thin omitted)

### Community 0 - "Board and Menu Flow"
Cohesion: 0.17
Nodes (5): Board, ClickListener, WelcomeMenu, ClickListener, ClickListener

### Community 2 - "Build and Packaging"
Cohesion: 0.15
Nodes (12): libGDX Wordmark, Packaging Rocket Icon, Rocket Window Icon (128 px), core module, gdx-liftoff, Gradle, Gradle wrapper, libGDX (+4 more)

### Community 5 - "Desktop Launcher and Icons"
Cohesion: 0.29
Nodes (4): Lwjgl3Launcher, Rocket Window Icon (16 px), Rocket Window Icon (32 px), Rocket Window Icon (64 px)

## Knowledge Gaps
- **8 isolated node(s):** `gdx-liftoff`, `Gradle wrapper`, `Gradle`, `libGDX Wordmark`, `White Image` (+3 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 38 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **9 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `StartupHelper` connect `JVM Startup Checks` to `Native Startup Dependencies`?**
  _High betweenness centrality (0.250) - this node is a cross-community bridge._
- **What connects `gdx-liftoff`, `Gradle wrapper`, `Gradle` to the rest of the system?**
  _8 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Why does `Rocket Window Icon (128 px)` connect `Build and Packaging` to `Desktop Launcher and Icons`?**
  _High betweenness centrality (0.210) - this node is a cross-community bridge._