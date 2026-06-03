package model;

public class Herbivore extends Animal implements Edible {
    private AnimalConfig config;

    public Herbivore(Position position, AnimalConfig config) {
        super(position, config.getCarryingCapacity() * 0.5, config.getCarryingCapacity(), config.getSpeed(), 2, config.getActionCost());
        this.config = config;
        setMovementStrategy(new Wandering());
        setReproductionStrategy(new Spawn(this));
    }

    @Override
    public void act(Ecosystem eco) {
        if (eco.getTickCount() % getSpeed() == 0) {
            findFood(eco);
            move(eco);
            loseEnergy(getActionCost());
        }
    }

    @Override
    public void findFood(Ecosystem ecosystem) {
        java.util.List<Cell> cells = ecosystem.getGrid().getAdjacentCells(getPosition());
        cells.add(ecosystem.getGrid().getCell(getPosition()));

        for (Cell cell : cells) {
            for (Organism org : cell.getOrganisms()) {
                if (org instanceof Producer && org.isAlive()) {
                    ((Producer) org).beEaten(this);
                    setTarget(null); // Stop hunting
                    return;
                }
            }
        }
    }

    @Override
    public double getNutritionalValue() {
        return getEnergy() * Organism.ENERGY_TRANSFER_RATE;
    }

    @Override
    public void beEaten(Organism eater) {
        eater.gainEnergy(getNutritionalValue());
        die();
    }

    @Override
    public Organism createOffspring(Position p) {
        return new Herbivore(p, this.config);
    }
}
