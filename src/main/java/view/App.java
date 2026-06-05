package view;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;

public class App extends Application {

    private static final String VIEW_PATH = "/view/%s.fxml";
    private static final String STYLESHEET = "/view/app.css";

    private static final int DEFAULT_WIDTH = 1200;
    private static final int DEFAULT_HEIGHT = 800;
    private static final int MIN_WIDTH = 820;
    private static final int MIN_HEIGHT = 620;

    private static Scene scene;
    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws IOException {
        primaryStage = stage;

        scene = new Scene(loadFXML("MainMenu"), DEFAULT_WIDTH, DEFAULT_HEIGHT);
        applyStylesheet(scene);

        stage.setTitle("Ecosystem Simulation");
        stage.setScene(scene);
        stage.setMinWidth(MIN_WIDTH);
        stage.setMinHeight(MIN_HEIGHT);

        // Route the native window-close button through our custom confirm dialog.
        stage.setOnCloseRequest(event -> {
            event.consume();
            requestQuit();
        });

        stage.show();
    }

    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    public static void requestQuit() {
        QuitDialog dialog = new QuitDialog();
        if (dialog.show() && primaryStage != null) {
            primaryStage.close();
        }
    }

    public static Stage getPrimaryStage() {
        return primaryStage;
    }

    private static Parent loadFXML(String fxml) throws IOException {
        String location = String.format(VIEW_PATH, fxml);
        URL resource = Objects.requireNonNull(
                App.class.getResource(location), "FXML not found on classpath: " + location);
        return new FXMLLoader(resource).load();
    }

    private static void applyStylesheet(Scene target) {
        URL css = App.class.getResource(STYLESHEET);
        if (css != null) {
            target.getStylesheets().add(css.toExternalForm());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}