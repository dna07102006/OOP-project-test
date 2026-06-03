package view;

import controller.SimulationEngine;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Slider;
import javafx.scene.paint.Color;
import java.io.IOException;
import model.Ecosystem;
import model.Grid;
import model.Organism;
import model.Producer;
import model.Herbivore;
import model.Carnivore;
import model.TrophicLevel;

public class SimulationScreenController {
    @FXML private Canvas gridCanvas;
    @FXML private LineChart<Number, Number> populationChart;
    @FXML private LineChart<Number, Number> energyChart;
    @FXML private Slider speedSlider;
    @FXML private NumberAxis xAxis;
    @FXML private NumberAxis energyXAxis;

    private SimulationEngine engine;
    
    private XYChart.Series<Number, Number> prodSeries = new XYChart.Series<>();
    private XYChart.Series<Number, Number> herbSeries = new XYChart.Series<>();
    private XYChart.Series<Number, Number> carnSeries = new XYChart.Series<>();

    private XYChart.Series<Number, Number> prodEnergy = new XYChart.Series<>();
    private XYChart.Series<Number, Number> herbEnergy = new XYChart.Series<>();
    private XYChart.Series<Number, Number> carnEnergy = new XYChart.Series<>();

    @FXML
    public void initialize() {
        engine = SimulationEngine.getInstance();
        engine.setOnTickUpdate(this::updateView);
        
        prodSeries.setName("Producers");
        herbSeries.setName("Herbivores");
        carnSeries.setName("Carnivores");
        populationChart.getData().addAll(prodSeries, herbSeries, carnSeries);

        prodEnergy.setName("Producers Energy");
        herbEnergy.setName("Herbivores Energy");
        carnEnergy.setName("Carnivores Energy");
        energyChart.getData().addAll(prodEnergy, herbEnergy, carnEnergy);

        speedSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            engine.setSimulationSpeed(newVal.intValue());
        });
        
        updateView();
    }

    private void updateView() {
        renderGrid();
        renderPopulationGraph();
        renderEnergyFlow();
    }

    private void renderGrid() {
        Ecosystem eco = engine.getEcosystem();
        if (eco == null) return;
        Grid grid = eco.getGrid();
        
        GraphicsContext gc = gridCanvas.getGraphicsContext2D();
        gc.clearRect(0, 0, gridCanvas.getWidth(), gridCanvas.getHeight());
        
        double cellWidth = gridCanvas.getWidth() / grid.getWidth();
        double cellHeight = gridCanvas.getHeight() / grid.getHeight();

        // Optimized rendering: draw a pixel for each organism
        for (Organism org : eco.getOrganisms()) {
            if (!org.isAlive()) continue;
            int x = org.getPosition().getX();
            int y = org.getPosition().getY();
            
            if (org instanceof Producer) {
                gc.setFill(Color.GREEN);
            } else if (org instanceof Herbivore) {
                gc.setFill(Color.BLUE);
            } else if (org instanceof Carnivore) {
                gc.setFill(Color.RED);
            }
            // For a 800x600 grid, cellWidth and cellHeight are 1
            // Draw slightly larger so they are visible
            gc.fillRect(x * cellWidth, y * cellHeight, Math.max(2, cellWidth), Math.max(2, cellHeight));
        }
    }

    private void renderPopulationGraph() {
        Ecosystem eco = engine.getEcosystem();
        if (eco == null) return;
        int tick = eco.getTickCount();
        
        if (tick % 10 == 0) {
            prodSeries.getData().add(new XYChart.Data<>(tick, eco.getPopulationCount(TrophicLevel.PRODUCER)));
            herbSeries.getData().add(new XYChart.Data<>(tick, eco.getPopulationCount(TrophicLevel.HERBIVORE)));
            carnSeries.getData().add(new XYChart.Data<>(tick, eco.getPopulationCount(TrophicLevel.CARNIVORE)));
            
            if (tick > xAxis.getUpperBound()) {
                xAxis.setUpperBound(tick + 50);
                xAxis.setLowerBound(tick - 50);
            }
        }
    }

    private void renderEnergyFlow() {
        Ecosystem eco = engine.getEcosystem();
        if (eco == null) return;
        int tick = eco.getTickCount();
        
        if (tick % 10 == 0) {
            prodEnergy.getData().add(new XYChart.Data<>(tick, eco.getTotalEnergy(TrophicLevel.PRODUCER)));
            herbEnergy.getData().add(new XYChart.Data<>(tick, eco.getTotalEnergy(TrophicLevel.HERBIVORE)));
            carnEnergy.getData().add(new XYChart.Data<>(tick, eco.getTotalEnergy(TrophicLevel.CARNIVORE)));
            
            if (tick > energyXAxis.getUpperBound()) {
                energyXAxis.setUpperBound(tick + 50);
                energyXAxis.setLowerBound(tick - 50);
            }
        }
    }

    @FXML
    private void playSimulation() {
        engine.start();
    }

    @FXML
    private void pauseSimulation() {
        engine.pause();
    }

    @FXML
    private void goBackToMenu() throws IOException {
        engine.pause();
        engine.setEcosystem(null);
        App.setRoot("MainMenu");
    }
}
