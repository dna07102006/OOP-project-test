package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SpawnTest {
    
    static class TestOrganism extends Organism {
        public TestOrganism(Position p, double e, double maxE) {
            super(p, e, maxE);
        }
        @Override
        public void act(Ecosystem eco) {}
        @Override
        public Organism createOffspring(Position p) { 
            return new TestOrganism(p, 50.0, 100.0); 
        }
    }

    @Test
    void testSpawningMechanics() {
        Organism org = new TestOrganism(new Position(0,0), 90.0, 100.0);
        Spawn spawn = new Spawn(org);
        
        assertTrue(spawn.canReproduce());
        
        Position spawnPos = new Position(1,1);
        Organism offspring = spawn.reproduce(spawnPos);
        
        assertNotNull(offspring);
        assertEquals(45.0, org.getEnergy()); // Lost 50% of 90.0
        
        assertFalse(spawn.canReproduce()); // 45.0 is not >= 80
    }
}
