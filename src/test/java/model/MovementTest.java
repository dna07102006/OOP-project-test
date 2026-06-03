package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MovementTest {
    
    private Ecosystem eco;
    private Animal animal;

    static class TestAnimal extends Animal {
        public TestAnimal(Position p) {
            super(p, 50.0, 100.0, 1, 2, 0.5);
        }
        @Override
        public void findFood(Ecosystem eco) {}
        @Override
        public void act(Ecosystem eco) {}
        @Override
        public Organism createOffspring(Position p) { return null; }
    }

    @BeforeEach
    void setup() {
        eco = new Ecosystem(new SimulationConfig(100, new java.util.HashMap<>())); // dummy config
        animal = new TestAnimal(new Position(5, 5));
        eco.addOrganism(animal);
    }

    @Test
    void testWanderingMovesToEmptyAdjacentCell() {
        Movement wandering = new Wandering();
        Position oldPos = animal.getPosition();
        
        boolean moved = wandering.executeMove(eco, animal);
        
        assertTrue(moved);
        assertNotEquals(oldPos, animal.getPosition());
        int dist = oldPos.distanceTo(animal.getPosition());
        assertTrue(dist == 1 || dist == 2); // Manhattan distance for 8-way adjacent is 1 or 2
    }

    @Test
    void testHuntingMovesTowardsTarget() {
        Movement hunting = new Hunting();
        animal.setTarget(new Position(8, 5));
        
        boolean moved = hunting.executeMove(eco, animal);
        
        assertTrue(moved);
        Position newPos = animal.getPosition();
        // Should move to (6, 5) which is distance 1 from (5,5) and distance 2 from (8,5)
        assertEquals(6, newPos.getX());
        assertEquals(5, newPos.getY());
    }
}
