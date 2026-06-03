package model;

public class Spawn implements Reproduction {
    private Organism parent;
    
    public Spawn(Organism parent) {
        this.parent = parent;
    }

    @Override
    public Organism reproduce(Position spawnPosition) {
        if (canReproduce()) {
            parent.loseEnergy(parent.getEnergy() * 0.5); // Spawning costs 50% of current energy
            return parent.createOffspring(spawnPosition);
        }
        return null;
    }

    @Override
    public boolean canReproduce() {
        return parent.getEnergy() >= parent.getMaxEnergy() * 0.8;
    }
}
