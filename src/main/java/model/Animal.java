package model;

public abstract class Animal extends Organism {
    private Movement movementStrategy;
    private int speed;
    private int visionRange;
    private double actionCost;
    private Position target;

    public Animal(Position position, double energy, double maxEnergy, int speed, int visionRange, double actionCost) {
        super(position, energy, maxEnergy);
        this.speed = speed;
        this.visionRange = visionRange;
        this.actionCost = actionCost;
    }

    public Movement getMovementStrategy() {
        return movementStrategy;
    }

    public void setMovementStrategy(Movement movementStrategy) {
        this.movementStrategy = movementStrategy;
    }

    public int getSpeed() {
        return speed;
    }

    public int getVisionRange() {
        return visionRange;
    }

    public double getActionCost() {
        return actionCost;
    }

    public Position getTarget() {
        return target;
    }

    public void setTarget(Position target) {
        this.target = target;
    }

    public void move(Ecosystem grid) {
        if (movementStrategy != null) {
            movementStrategy.executeMove(grid, this);
        }
    }

    public abstract void findFood(Ecosystem ecosystem);
}