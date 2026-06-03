package model;

import java.util.Random;

public class ScatteredSpawn implements Reproduction {
    private Organism parent;
    private Grid grid;
    private Random random = new Random();

    public ScatteredSpawn(Organism parent) {
        this.parent = parent;
    }

    public void setGrid(Grid grid) {
        this.grid = grid;
    }

    @Override
    public Organism reproduce(Position spawnPosition) {
        if (grid == null) return null; // Cannot spawn if grid bounds are unknown
        
        if (canReproduce()) {
            // Find all empty cells in the grid
            java.util.List<Cell> emptyCells = new java.util.ArrayList<>();
            for (int x = 0; x < grid.getWidth(); x++) {
                for (int y = 0; y < grid.getHeight(); y++) {
                    Cell cell = grid.getCell(new Position(x, y));
                    if (cell != null && cell.isEmpty()) {
                        emptyCells.add(cell);
                    }
                }
            }

            if (emptyCells.isEmpty()) return null; // Nowhere to spawn!

            parent.loseEnergy(parent.getEnergy() * 0.5);
            Cell targetCell = emptyCells.get(random.nextInt(emptyCells.size()));
            return parent.createOffspring(targetCell.getPosition());
        }
        return null;
    }

    @Override
    public boolean canReproduce() {
        return parent.getEnergy() >= parent.getMaxEnergy() * 0.8;
    }
}
