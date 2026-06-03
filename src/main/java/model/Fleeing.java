package model;

public class Fleeing implements Movement {
    @Override
    public boolean executeMove(Ecosystem eco, Animal animal) {
        // Find predator and move in opposite direction
        // Basic placeholder for now
        return new Wandering().executeMove(eco, animal);
    }
}
