package view;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import java.io.IOException;

public class HelpMenuController {

    @FXML
    private TextArea rulesText;

    @FXML
    public void initialize() {
        rulesText.setText("Ecosystem Simulation Rules:\n\n" +
                "1. Producers grow and spread over time, gaining energy from the sun.\n" +
                "2. Herbivores wander around looking for producers to eat.\n" +
                "3. Carnivores hunt herbivores.\n" +
                "4. All animals lose energy every time they move.\n" +
                "5. If an organism's energy drops to 0, it dies.\n" +
                "6. If an organism gathers enough energy, it reproduces.");
    }

    @FXML
    private void closeHelp() throws IOException {
        App.setRoot("MainMenu");
    }
}
