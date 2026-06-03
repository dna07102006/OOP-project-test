package model;

public class Spawn implements Reproduction {
    private Organism parent;
    
    public Spawn(Organism parent) {
        this.parent = parent;
    }

    @Override
    public Organism reproduce(Position spawnPosition) {
        if (spawnPosition == null) return null; // Cannot spawn without an adjacent position
        if (canReproduce()) {
            parent.loseEnergy(parent.getEnergy() * 0.3); // Spawning costs 30% of current energy instead of 50%
            return parent.createOffspring(spawnPosition);
        }
        return null;
    }

    @Override
    public boolean canReproduce() {
        return parent.getEnergy() >= parent.getMaxEnergy() * 0.6; // Reproduce at 60% instead of 80%
    }
}
