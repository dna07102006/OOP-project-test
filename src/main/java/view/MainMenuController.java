package view;

import model.AnimalConfig;
import model.ProducerConfig;
import model.SimulationConfig;
import model.SpeciesConfig;
import model.Ecosystem;
import model.TrophicLevel;
import model.BalancedScenario;
import model.ExtinctionScenario;
import model.OverpopulationScenario;
import model.Scenario;
import javafx.fxml.FXML;
import controller.SimulationEngine;

import java.io.IOException;
import java.util.EnumMap;
import java.util.Map;
public class MainMenuController {
    private static final int DEFAULT_TICK_SPEED_MS = 100;

    @FXML
    private void startExtinction() throws IOException {
        startSimulation(new ExtinctionScenario());
    }

    @FXML
    private void startOverpopulation() throws IOException {
        startSimulation(new OverpopulationScenario());
    }

    @FXML
    private void startBalanced() throws IOException {
        startSimulation(new BalancedScenario());
    }

    private void startSimulation(Scenario scenario) throws IOException {
        prepareEngine(scenario);
        App.setRoot("SimulationScreen");
    }

    private void prepareEngine(Scenario scenario) {
        try {
            SimulationEngine engine = SimulationEngine.getInstance();
            if (engine == null) {
                return; // Engine not available yet (model still under construction).
            }
            SimulationConfig config = createDefaultConfig();
            Ecosystem ecosystem = new Ecosystem(config);
            ecosystem.loadScenario(scenario);

            engine.setConfig(config);
            engine.setEcosystem(ecosystem);
        } catch (Exception ex) {
            System.err.println("Could not prepare simulation engine: " + ex.getMessage());
        }
    }

    private SimulationConfig createDefaultConfig() {
        Map<TrophicLevel, SpeciesConfig> species = new EnumMap<>(TrophicLevel.class);
        species.put(TrophicLevel.PRODUCER,
                new ProducerConfig(0.02, 0.20, 0.8, 400, 1.5, 5));
        species.put(TrophicLevel.HERBIVORE,
                new AnimalConfig(0.05, 0.10, 0.6, 150, 1, 0.5));
        species.put(TrophicLevel.CARNIVORE,
                new AnimalConfig(0.05, 0.06, 0.5, 60, 2, 0.8));
        return new SimulationConfig(DEFAULT_TICK_SPEED_MS, species);
    }

    @FXML
    private void openHelp() throws IOException {
        App.setRoot("HelpMenu");
    }

    @FXML
    private void quit() {
        App.requestQuit();
    }
}