package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.net.URL;

public class QuitDialog {

    private static final String STYLESHEET = "/view/app.css";

    private Stage dialogStage;
    private boolean confirmed = false;

    public boolean show() {
        build();
        dialogStage.showAndWait();
        return confirmed;
    }

    /** Constructs the dialog scene graph and applies styling. */
    private void build() {
        dialogStage = new Stage();
        dialogStage.initModality(Modality.APPLICATION_MODAL);
        dialogStage.initStyle(StageStyle.TRANSPARENT);
        if (App.getPrimaryStage() != null) {
            dialogStage.initOwner(App.getPrimaryStage());
        }

        Label title = new Label("Quit Simulation?");
        title.getStyleClass().add("dialog-title");

        Label message = new Label(
                "Are you sure you want to exit the Ecosystem Simulation? "
                        + "Any unsaved progress will be lost.");
        message.getStyleClass().add("dialog-message");
        message.setWrapText(true);

        Button cancelButton = new Button("Cancel");
        cancelButton.getStyleClass().addAll("dialog-button", "dialog-button-secondary");
        cancelButton.setCancelButton(true);
        cancelButton.setOnAction(e -> cancel());

        Button quitButton = new Button("Yes, Quit");
        quitButton.getStyleClass().addAll("dialog-button", "dialog-button-danger");
        quitButton.setDefaultButton(true);
        quitButton.setOnAction(e -> confirm());

        HBox buttonRow = new HBox(12, cancelButton, quitButton);
        buttonRow.setAlignment(Pos.CENTER_RIGHT);

        VBox card = new VBox(16, title, message, buttonRow);
        card.getStyleClass().add("dialog-card");
        card.setPadding(new Insets(26));

        // Outer padding leaves room for the card's drop shadow.
        VBox root = new VBox(card);
        root.getStyleClass().add("dialog-backdrop");
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(24));

        Scene scene = new Scene(root);
        scene.setFill(null); // transparent so only the styled card shows
        applyStylesheet(scene);

        dialogStage.setScene(scene);
    }

    public void confirm() {
        confirmed = true;
        close();
    }

    public void cancel() {
        confirmed = false;
        close();
    }

    private void close() {
        if (dialogStage != null) {
            dialogStage.close();
        }
    }

    private void applyStylesheet(Scene scene) {
        URL css = QuitDialog.class.getResource(STYLESHEET);
        if (css != null) {
            scene.getStylesheets().add(css.toExternalForm());
        }
    }
}