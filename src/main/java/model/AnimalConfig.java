package model;

public class AnimalConfig extends SpeciesConfig {
    private int speed;
    private double actionCost;

    public AnimalConfig(double deathRate, double birthRate, double energyEfficiency, int carryingCapacity, int speed, double actionCost) {
        super(deathRate, birthRate, energyEfficiency, carryingCapacity);
        this.speed = speed;
        this.actionCost = actionCost;
    }

    public int getSpeed() { return speed; }
    public void setSpeed(int speed) { this.speed = speed; }

    public double getActionCost() { return actionCost; }
    public void setActionCost(double actionCost) { this.actionCost = actionCost; }
}
