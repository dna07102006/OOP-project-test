package view;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

import java.io.IOException;


public class HelpMenuController {

    @FXML
    private TextArea rulesText;

    @FXML
    public void initialize() {
        rulesText.setText(buildHelpContent());
        rulesText.positionCaret(0);
    }

    /** Builds the static help text shown to the user. */
    private String buildHelpContent() {
        return """
                ECOSYSTEM SIMULATION — HELP & RULES

                OVERVIEW
                This is a grid-based predator–prey simulation. Each cell of the grid
                can hold organisms that live, move, feed, reproduce and die over a
                series of discrete time steps called "ticks".

                THE THREE TROPHIC LEVELS
                  • Producers  (green)  — plants that gain energy by photosynthesis.
                  • Herbivores (blue)   — animals that eat producers.
                  • Carnivores (red)    — animals that hunt herbivores.

                CORE RULES
                  1. Every tick, organisms act: producers grow, animals search for
                     food, move, eat, and may reproduce when they have enough energy.
                  2. Acting costs energy. An organism that runs out of energy dies.
                  3. Reproduction creates offspring in nearby empty cells, subject to
                     each species' carrying capacity.
                  4. Population and energy totals are charted live on the right.

                SCENARIOS
                  • Extinction     — a fragile world prone to population collapse.
                  • Overpopulation — abundant resources that can boom then crash.
                  • Balanced       — tuned for a stable, oscillating equilibrium.

                CONTROLS (on the simulation screen)
                  • Play      — start advancing the simulation.
                  • Pause     — freeze the current state.
                  • Speed     — drag the slider to change milliseconds per tick
                                (left = faster, right = slower).
                  • Back      — return to this main menu.

                TIP
                Watch the Population and Energy Flow charts to spot predator–prey
                cycles: prey rises, predators follow, prey falls, predators starve,
                and the cycle repeats.
                """;
    }

    @FXML
    private void closeHelp() throws IOException {
        App.setRoot("MainMenu");
    }
}