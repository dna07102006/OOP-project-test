package model;

public class ProducerConfig extends SpeciesConfig {
    private double photosynthesisRate;
    private int spawnInterval;

    public ProducerConfig(double deathRate, double birthRate, double energyEfficiency, int carryingCapacity, double photosynthesisRate, int spawnInterval) {
        super(deathRate, birthRate, energyEfficiency, carryingCapacity);
        this.photosynthesisRate = photosynthesisRate;
        this.spawnInterval = spawnInterval;
    }

    public double getPhotosynthesisRate() { return photosynthesisRate; }
    public void setPhotosynthesisRate(double rate) { this.photosynthesisRate = rate; }

    public int getSpawnInterval() { return spawnInterval; }
    public void setSpawnInterval(int interval) { this.spawnInterval = interval; }
}
