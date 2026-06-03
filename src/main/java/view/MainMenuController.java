package view;

import javafx.fxml.FXML;
import java.io.IOException;
import java.util.HashMap;
import controller.SimulationEngine;
import model.SimulationConfig;
import model.Ecosystem;
import model.ExtinctionScenario;
import model.OverpopulationScenario;
import model.BalancedScenario;

public class MainMenuController {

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

    private void startSimulation(model.Scenario scenario) throws IOException {
        SimulationConfig config = new SimulationConfig(100, new HashMap<>());
        Ecosystem eco = new Ecosystem(config);
        SimulationEngine engine = SimulationEngine.getInstance();
        engine.setConfig(config);
        engine.setEcosystem(eco);
        eco.loadScenario(scenario);
        
        App.setRoot("SimulationScreen");
    }

    @FXML
    private void openHelp() throws IOException {
        App.setRoot("HelpMenu");
    }

    @FXML
    private void quit() {
        QuitDialog dialog = new QuitDialog();
        if (dialog.show()) {
            dialog.confirm();
        } else {
            dialog.cancel();
        }
    }
}
