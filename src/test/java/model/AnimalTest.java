package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AnimalTest {
    
    static class TestAnimal extends Animal {
        public TestAnimal(Position p, double e, double maxE) {
            super(p, e, maxE, 1, 2, 0.5);
        }
        @Override
        public void findFood(Ecosystem eco) {}
        @Override
        public void act(Ecosystem eco) {}
        @Override
        public Organism createOffspring(Position p) { return null; }
    }

    @Test
    void testAnimalTargetingAndGetters() {
        Animal animal = new TestAnimal(new Position(0,0), 50.0, 100.0);
        
        assertEquals(1, animal.getSpeed());
        assertEquals(2, animal.getVisionRange());
        assertEquals(0.5, animal.getActionCost());
        
        assertNull(animal.getTarget());
        
        Position targetPos = new Position(5,5);
        animal.setTarget(targetPos);
        assertEquals(targetPos, animal.getTarget());
    }
}
