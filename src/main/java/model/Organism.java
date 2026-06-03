package model;

public abstract class Organism {
    public static final double ENERGY_TRANSFER_RATE = 0.10;
    
    private double energy;
    private Position position;
    private boolean isAlive;
    private double maxEnergy;
    
    // The reproduction strategy (Strategy Pattern)
    private Reproduction reproduction;

    public Organism(Position position, double energy, double maxEnergy) {
        this.position = position;
        this.energy = energy;
        this.maxEnergy = maxEnergy;
        this.isAlive = true;
    }

    public void setReproductionStrategy(Reproduction reproduction) {
        this.reproduction = reproduction;
    }

    public Reproduction getReproductionStrategy() {
        return reproduction;
    }

    public double getEnergy() {
        return energy;
    }

    public double getMaxEnergy() {
        return maxEnergy;
    }

    public void setEnergy(double energy) {
        this.energy = Math.min(energy, maxEnergy);
        if (this.energy <= 0) {
            die();
        }
    }

    public void gainEnergy(double amount) {
        setEnergy(this.energy + amount);
    }

    public void loseEnergy(double amount) {
        setEnergy(this.energy - amount);
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position newPos) {
        this.position = newPos;
    }

    public boolean isAlive() {
        return isAlive;
    }

    public void die() {
        this.isAlive = false;
    }

    public abstract void act(Ecosystem eco);
    public abstract Organism createOffspring(Position p);
}
