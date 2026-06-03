# Ecosystem Project: 5-Person Team Work Allocation

Below is a mockup sheet breaking down the development of the Ecosystem Simulation project for a 5-person team. The workload is divided logically across the MVC architecture, simulation engine, and game logic to minimize merge conflicts and ensure clear ownership.

| Team Member | Role / Title | Primary Responsibilities | Key Files / Packages |
| :--- | :--- | :--- | :--- |
| **Person 1** | **Core Engine Architect** | Responsible for the foundation of the simulation. Handles spatial mapping, the main simulation tick loop, and the data structures holding the entities. | `model/Ecosystem.java`<br>`model/Grid.java`<br>`model/Cell.java`<br>`model/Position.java` |
| **Person 2** | **Biological Entities Modeler** | Designs the class hierarchy for lifeforms. Manages base stats (energy, health), trophic levels, and the core differences between plants and animals. | `model/Organism.java`<br>`model/Producer.java`<br>`model/Herbivore.java`<br>`model/Carnivore.java`<br>`model/TrophicLevel.java` |
| **Person 3** | **Behavior & AI Engineer** | Implements the Strategy Patterns for how entities interact with the world (moving, hunting, escaping, breeding, spawning). | `model/Reproduction.java`<br>`model/Movement.java`<br>`model/Hunting.java`<br>`model/Fleeing.java`<br>`model/Wandering.java`<br>`model/Spawn.java` |
| **Person 4** | **UI/UX & Visualization Developer** | Responsible for the graphical representation of the ecosystem. Builds the UI layout, draws the grid, animates sprites, handles user inputs, implements real-time data charts, and creates advanced CSS theming. | `view/SimulationScreen.fxml`<br>`view/*` (Renderers/Charts)<br>CSS Styling |
| **Person 5** | **Systems Integrator & Config** | Wires the Model to the View via the Controller. Handles the game loop (AnimationTimer), configuration loading, testing, and scenario setups. | `model/SimulationConfig.java`<br>`model/SpeciesConfig.java`<br>`model/Scenario.java`<br>`controller/MainController.java` |

## Task Breakdown & Milestones

### Phase 1: Foundation (Week 1)
*   **Person 1:** Build the 2D `Grid` and `Cell` system. Write unit tests for position validation.
*   **Person 2:** Draft the abstract `Organism` class and basic subclasses (`Producer`).
*   **Person 3:** Create interfaces for `Movement` and `Reproduction`.
*   **Person 4:** Setup the JavaFX project, load `SimulationScreen.fxml`, draw an empty canvas, and establish the base CSS styling architecture (including a custom application theme).
*   **Person 5:** Create the `SimulationConfig` structures and a basic Main application entry point.

### Phase 2: Core Logic & Integration (Week 2)
*   **Person 1:** Implement the `Ecosystem.tick()` loop. Handle organism addition/removal safely.
*   **Person 2:** Flesh out `Herbivore` and `Carnivore` specific stats (energy consumption).
*   **Person 3:** Implement concrete behaviors: `Wandering`, `Hunting`, and `Spawning`.
*   **Person 4:** Render the grid and entities. Implement **smooth movement animations** (interpolation) so organisms don't just teleport between grid cells, making the simulation feel alive.
*   **Person 5:** Connect the `Ecosystem.tick()` to the UI via an `AnimationTimer`. Pass config data into the model.

### Phase 3: Polish & Scenarios (Week 3)
*   **Person 1:** Optimize grid lookups (e.g., getting adjacent cells efficiently).
*   **Person 2:** Balance energy drain vs. food value for different trophic levels.
*   **Person 3:** Fine-tune the `Fleeing` AI and `Reproduction` triggers.
*   **Person 4:** Add playback UI controls (Play, Pause, Speed). Build **real-time population charts** tracking species demographics. Implement **click-to-inspect** interaction so users can click an organism to see its stats.
*   **Person 5:** Build out `Scenario.java` to allow loading presets (e.g., "Overpopulation", "Drought"). Ensure the MVC loops cleanly.

> [!TIP]
> **Collaboration:** Person 1 and Person 3 need to communicate heavily, as behaviors (Person 3) rely on grid queries (Person 1). Person 4 and Person 5 will work closely to ensure the UI correctly polls the simulation state without modifying it.
