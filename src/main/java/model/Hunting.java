package model;

import java.util.List;

public class Hunting implements Movement {
    @Override
    public boolean executeMove(Ecosystem eco, Animal animal) {
        if (animal.getTarget() == null) {
            return new Wandering().executeMove(eco, animal);
        }

        List<Cell> emptyCells = eco.getGrid().getAdjacentCells(animal.getPosition())
                .stream()
                .filter(Cell::isEmpty)
                .toList();

        if (emptyCells.isEmpty()) return false;

        Cell bestCell = null;
        int minDistance = Integer.MAX_VALUE;

        for (Cell cell : emptyCells) {
            int dist = cell.getPosition().distanceTo(animal.getTarget());
            if (dist < minDistance) {
                minDistance = dist;
                bestCell = cell;
            }
        }

        if (bestCell != null) {
            eco.getGrid().getCell(animal.getPosition()).removeOrganism(animal);
            animal.setPosition(bestCell.getPosition());
            bestCell.addOrganism(animal);
            return true;
        }
        return false;
    }
}