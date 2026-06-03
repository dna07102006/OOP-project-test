package model;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Ecosystem {
    private final Grid grid;
    private final List<Organism> organisms;
    private SimulationConfig config;
    private int tickCount;

    public Ecosystem(SimulationConfig config) {
        this.config = config;
        this.grid = new Grid(30, 30); // Smaller grid for larger cells
        this.organisms = new CopyOnWriteArrayList<>();
        this.tickCount = 0;
    }

    public void tick() {
        tickCount++;
        List<Organism> currentOrganisms = new ArrayList<>(organisms);
        for (Organism org : currentOrganisms) {
            if (org.isAlive()) {
                org.act(this);
            }
        }
        // Reproduction phase
        for (Organism org : currentOrganisms) {
            if (org.isAlive() && org.getReproductionStrategy() != null && org.getReproductionStrategy().canReproduce()) {
                java.util.List<Cell> emptyCells = grid.getAdjacentCells(org.getPosition())
                        .stream().filter(Cell::isEmpty).toList();
                        
                Position targetPos = null;
                if (!emptyCells.isEmpty()) {
                    targetPos = emptyCells.get(0).getPosition();
                }
                
                Organism offspring = org.getReproductionStrategy().reproduce(targetPos);
                if (offspring != null) {
                    addOrganism(offspring);
                }
            }
        }

        organisms.removeIf(org -> {
            if (!org.isAlive()) {
                Cell cell = grid.getCell(org.getPosition());
                if (cell != null) {
                    cell.removeOrganism(org);
                }
                return true;
            }
            return false;
        });
    }

    public Grid getGrid() {
        return grid;
    }

    public int getTickCount() {
        return tickCount;
    }

    public SimulationConfig getConfig() {
        return config;
    }

    public List<Organism> getOrganisms() {
        return organisms;
    }

    public void addOrganism(Organism organism) {
        organisms.add(organism);
        Cell cell = grid.getCell(organism.getPosition());
        if (cell != null) {
            cell.addOrganism(organism);
        }
    }

    public void removeOrganism(Organism organism) {
        organisms.remove(organism);
        Cell cell = grid.getCell(organism.getPosition());
        if (cell != null) {
            cell.removeOrganism(organism);
        }
    }

    public void loadScenario(Scenario scenario) {
        for(Organism org : organisms) {
            Cell cell = grid.getCell(org.getPosition());
            if (cell != null) cell.removeOrganism(org);
        }
        organisms.clear();
        tickCount = 0;
        scenario.setup(this);
    }

    public int getPopulationCount(TrophicLevel level) {
        return (int) organisms.stream()
                .filter(org -> matchesLevel(org, level))
                .count();
    }
    
    public double getTotalEnergy(TrophicLevel level) {
        return organisms.stream()
                .filter(org -> matchesLevel(org, level))
                .mapToDouble(Organism::getEnergy)
                .sum();
    }

    private boolean matchesLevel(Organism org, TrophicLevel level) {
        switch (level) {
            case PRODUCER: return org instanceof Producer;
            case HERBIVORE: return org instanceof Herbivore;
            case CARNIVORE: return org instanceof Carnivore;
            default: return false;
        }
    }
}
