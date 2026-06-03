package model;

import java.util.Map;

public class SimulationConfig {
    private int simulationSpeed;
    private Map<TrophicLevel, SpeciesConfig> speciesConfigs;

    public SimulationConfig(int simulationSpeed, Map<TrophicLevel, SpeciesConfig> speciesConfigs) {
        this.simulationSpeed = simulationSpeed;
        this.speciesConfigs = speciesConfigs;
    }

    public int getSimulationSpeed() {
        return simulationSpeed;
    }

    public void setSimulationSpeed(int speed) {
        this.simulationSpeed = speed;
    }

    public SpeciesConfig getSpeciesConfig(TrophicLevel level) {
        return speciesConfigs.get(level);
    }
}
