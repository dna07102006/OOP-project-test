package model;

public abstract class SpeciesConfig {
    private double deathRate;
    private double birthRate;
    private double energyEfficiency;
    private int carryingCapacity;

    public SpeciesConfig(double deathRate, double birthRate, double energyEfficiency, int carryingCapacity) {
        this.deathRate = deathRate;
        this.birthRate = birthRate;
        this.energyEfficiency = energyEfficiency;
        this.carryingCapacity = carryingCapacity;
    }

    public double getDeathRate() { return deathRate; }
    public void setDeathRate(double rate) { this.deathRate = rate; }

    public double getBirthRate() { return birthRate; }
    public void setBirthRate(double rate) { this.birthRate = rate; }

    public double getEnergyEfficiency() { return energyEfficiency; }
    public void setEnergyEfficiency(double efficiency) { this.energyEfficiency = efficiency; }

    public int getCarryingCapacity() { return carryingCapacity; }
    public void setCarryingCapacity(int capacity) { this.carryingCapacity = capacity; }
}
