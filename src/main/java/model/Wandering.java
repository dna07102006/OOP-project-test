package model;

import java.util.List;
import java.util.Random;

public class Wandering implements Movement {
    private Random random = new Random();

    @Override
    public boolean executeMove(Ecosystem eco, Animal animal) {
        List<Cell> emptyCells = eco.getGrid().getAdjacentCells(animal.getPosition())
                .stream()
                .filter(Cell::isEmpty)
                .toList();

        if (!emptyCells.isEmpty()) {
            Cell target = emptyCells.get(random.nextInt(emptyCells.size()));
            eco.getGrid().getCell(animal.getPosition()).removeOrganism(animal);
            animal.setPosition(target.getPosition());
            target.addOrganism(animal);
            return true;
        }
        return false;
    }
}