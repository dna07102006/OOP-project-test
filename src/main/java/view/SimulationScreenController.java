package view;

import controller.*;
import model.Ecosystem;
import model.Grid;
import model.Position;
import model.TrophicLevel;
import model.Carnivore;
import model.Herbivore;
import model.Organism;
import model.Producer;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Slider;
import javafx.scene.paint.Color;
import javafx.util.Duration;

import java.io.IOException;
import java.util.List;


public class SimulationScreenController {
    @FXML private Canvas gridCanvas;
    @FXML private LineChart<Number, Number> populationChart;
    @FXML private LineChart<Number, Number> energyChart;
    @FXML private Slider speedSlider;
    @FXML private NumberAxis xAxis;
    @FXML private NumberAxis energyXAxis;

    private SimulationEngine engine;
    private Timeline timeline;

    private final XYChart.Series<Number, Number> prodSeries = new XYChart.Series<>();
    private final XYChart.Series<Number, Number> herbSeries = new XYChart.Series<>();
    private final XYChart.Series<Number, Number> carnSeries = new XYChart.Series<>();

    private final XYChart.Series<Number, Number> prodEnergy = new XYChart.Series<>();
    private final XYChart.Series<Number, Number> herbEnergy = new XYChart.Series<>();
    private final XYChart.Series<Number, Number> carnEnergy = new XYChart.Series<>();

    private static final int FALLBACK_GRID_SIZE = 40;   // used when no grid is available
    private static final int VISIBLE_TICK_WINDOW = 100; // sliding chart window
    private static final Color BACKGROUND = Color.web("#0f1a17");
    private static final Color GRID_LINE = Color.web("#1d2b27");
    private static final Color PRODUCER_COLOR = Color.web("#48c774");
    private static final Color HERBIVORE_COLOR = Color.web("#3e8ed0");
    private static final Color CARNIVORE_COLOR = Color.web("#f14668");

    @FXML
    public void initialize() {
        engine = SimulationEngine.getInstance();

        initCharts();
        initSpeedControl();
        buildTimeline(currentSpeedMillis());

        // Draw the initial (possibly empty) state so the screen is never blank.
        updateView();
    }

    private void initCharts() {
        prodSeries.setName("Producers");
        herbSeries.setName("Herbivores");
        carnSeries.setName("Carnivores");
        populationChart.getData().setAll(List.of(prodSeries, herbSeries, carnSeries));

        prodEnergy.setName("Producers");
        herbEnergy.setName("Herbivores");
        carnEnergy.setName("Carnivores");
        energyChart.getData().setAll(List.of(prodEnergy, herbEnergy, carnEnergy));
    }

    private void initSpeedControl() {
        if (speedSlider == null) {
            return;
        }
        speedSlider.valueProperty().addListener((obs, oldVal, newVal) ->
                applySpeed(newVal.intValue()));
    }

    private int currentSpeedMillis() {
        return speedSlider != null ? (int) speedSlider.getValue() : 100;
    }

    private void applySpeed(int millisPerTick) {
        boolean wasRunning = timeline != null && timeline.getStatus() == Animation.Status.RUNNING;
        buildTimeline(Math.max(1, millisPerTick));
        if (wasRunning) {
            timeline.play();
        }
    }

    private void buildTimeline(int millisPerTick) {
        if (timeline != null) {
            timeline.stop();
        }
        timeline = new Timeline(new KeyFrame(Duration.millis(millisPerTick), e -> onTick()));
        timeline.setCycleCount(Animation.INDEFINITE);
    }

    private void onTick() {
        if (engine != null) {
            engine.step();
        }
        updateView();
    }

    private void updateView() {
        renderGrid();
        renderPopulationGraph();
        renderEnergyFlow();
    }

    private Ecosystem currentEcosystem() {
        return engine != null ? engine.getEcosystem() : null;
    }

    private void renderGrid() {
        GraphicsContext gc = gridCanvas.getGraphicsContext2D();
        double canvasWidth = gridCanvas.getWidth();
        double canvasHeight = gridCanvas.getHeight();

        Ecosystem ecosystem = currentEcosystem();
        Grid grid = ecosystem != null ? ecosystem.getGrid() : null;

        int cols = grid != null && grid.getWidth() > 0 ? grid.getWidth() : FALLBACK_GRID_SIZE;
        int rows = grid != null && grid.getHeight() > 0 ? grid.getHeight() : FALLBACK_GRID_SIZE;
        double cell = Math.min(canvasWidth / cols, canvasHeight / rows);

        gc.setFill(BACKGROUND);
        gc.fillRect(0, 0, canvasWidth, canvasHeight);

        gc.setStroke(GRID_LINE);
        gc.setLineWidth(1);
        for (int c = 0; c <= cols; c++) {
            gc.strokeLine(c * cell, 0, c * cell, rows * cell);
        }
        for (int r = 0; r <= rows; r++) {
            gc.strokeLine(0, r * cell, cols * cell, r * cell);
        }

        if (ecosystem == null) {
            return;
        }
        List<Organism> organisms = ecosystem.getOrganisms();
        if (organisms == null) {
            return;
        }
        for (Organism organism : organisms) {
            if (organism == null || !organism.isAlive()) {
                continue;
            }
            Position pos = organism.getPosition();
            if (pos == null) {
                continue;
            }
            gc.setFill(colorFor(organism));
            double x = pos.getX() * cell;
            double y = pos.getY() * cell;
            gc.fillOval(x + 1, y + 1, cell - 2, cell - 2);
        }
    }

    private Color colorFor(Organism organism) {
        if (organism instanceof Carnivore) {
            return CARNIVORE_COLOR;
        }
        if (organism instanceof Herbivore) {
            return HERBIVORE_COLOR;
        }
        if (organism instanceof Producer) {
            return PRODUCER_COLOR;
        }
        return Color.GRAY;
    }

    private void renderPopulationGraph() {
        Ecosystem ecosystem = currentEcosystem();
        if (ecosystem == null) {
            return;
        }
        int tick = ecosystem.getTickCount();
        addPoint(prodSeries, tick, ecosystem.getPopulationCount(TrophicLevel.PRODUCER));
        addPoint(herbSeries, tick, ecosystem.getPopulationCount(TrophicLevel.HERBIVORE));
        addPoint(carnSeries, tick, ecosystem.getPopulationCount(TrophicLevel.CARNIVORE));
        slideWindow(xAxis, tick);
    }

    private void renderEnergyFlow() {
        Ecosystem ecosystem = currentEcosystem();
        if (ecosystem == null) {
            return;
        }
        int tick = ecosystem.getTickCount();
        addPoint(prodEnergy, tick, ecosystem.getTotalEnergy(TrophicLevel.PRODUCER));
        addPoint(herbEnergy, tick, ecosystem.getTotalEnergy(TrophicLevel.HERBIVORE));
        addPoint(carnEnergy, tick, ecosystem.getTotalEnergy(TrophicLevel.CARNIVORE));
        slideWindow(energyXAxis, tick);
    }

    private void addPoint(XYChart.Series<Number, Number> series, int tick, Number value) {
        series.getData().add(new XYChart.Data<>(tick, value));
        while (series.getData().size() > VISIBLE_TICK_WINDOW + 1) {
            series.getData().remove(0);
        }
    }

    private void slideWindow(NumberAxis axis, int tick) {
        if (axis == null) {
            return;
        }
        int upper = Math.max(VISIBLE_TICK_WINDOW, tick);
        axis.setLowerBound(Math.max(0, upper - VISIBLE_TICK_WINDOW));
        axis.setUpperBound(upper);
    }

    @FXML
    private void playSimulation() {
        if (timeline == null) {
            buildTimeline(currentSpeedMillis());
        }
        timeline.play();
    }

    @FXML
    private void pauseSimulation() {
        if (timeline != null) {
            timeline.pause();
        }
    }

    @FXML
    private void goBackToMenu() throws IOException {
        if (timeline != null) {
            timeline.stop();
        }
        App.setRoot("MainMenu");
    }
}