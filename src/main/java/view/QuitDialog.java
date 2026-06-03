package view;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.application.Platform;
import java.util.Optional;

public class QuitDialog {

    public boolean show() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Quit Simulation");
        alert.setHeaderText("Are you sure you want to quit?");
        alert.setContentText("All progress will be lost.");
        Optional<ButtonType> result = alert.showAndWait();
        return result.isPresent() && result.get() == ButtonType.OK;
    }

    public void confirm() {
        Platform.exit();
        System.exit(0);
    }

    public void cancel() {
        // Do nothing
    }
}
