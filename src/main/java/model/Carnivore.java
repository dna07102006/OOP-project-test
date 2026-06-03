package model;

public class Carnivore extends Animal {
    private AnimalConfig config;

    public Carnivore(Position position, AnimalConfig config) {
        super(position, config.getCarryingCapacity() * 0.5, config.getCarryingCapacity(), config.getSpeed(), 4, config.getActionCost());
        this.config = config;
        setMovementStrategy(new Hunting());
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
        // If already next to or on top of target, eat it
        java.util.List<Cell> cells = ecosystem.getGrid().getAdjacentCells(getPosition());
        cells.add(ecosystem.getGrid().getCell(getPosition()));

        for (Cell cell : cells) {
            for (Organism org : cell.getOrganisms()) {
                if (org instanceof Herbivore && org.isAlive()) {
                    ((Herbivore) org).beEaten(this);
                    setTarget(null);
                    return;
                }
            }
        }

        // Otherwise scan within vision range
        int vision = getVisionRange();
        Position myPos = getPosition();
        Organism closestPrey = null;
        int minDistance = Integer.MAX_VALUE;

        for (int dx = -vision; dx <= vision; dx++) {
            for (int dy = -vision; dy <= vision; dy++) {
                Position p = new Position(myPos.getX() + dx, myPos.getY() + dy);
                Cell cell = ecosystem.getGrid().getCell(p);
                if (cell != null) {
                    for (Organism org : cell.getOrganisms()) {
                        if (org instanceof Herbivore && org.isAlive()) {
                            int dist = myPos.distanceTo(p);
                            if (dist < minDistance) {
                                minDistance = dist;
                                closestPrey = org;
                            }
                        }
                    }
                }
            }
        }

        if (closestPrey != null) {
            setTarget(closestPrey.getPosition());
        }
    }

    @Override
    public Organism createOffspring(Position p) {
        return new Carnivore(p, this.config);
    }
}
