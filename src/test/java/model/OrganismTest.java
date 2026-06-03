package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OrganismTest {
    
    static class TestOrganism extends Organism {
        public TestOrganism(Position p, double e, double maxE) {
            super(p, e, maxE);
        }
        @Override
        public void act(Ecosystem eco) {}
        @Override
        public Organism createOffspring(Position p) { return null; }
    }

    @Test
    void testEnergyManagementAndDeath() {
        Organism org = new TestOrganism(new Position(0,0), 50.0, 100.0);
        
        assertTrue(org.isAlive());
        assertEquals(50.0, org.getEnergy());
        
        org.gainEnergy(10.0);
        assertEquals(60.0, org.getEnergy());
        
        org.gainEnergy(100.0);
        assertEquals(100.0, org.getEnergy()); // Caps at max
        
        org.loseEnergy(100.0);
        assertFalse(org.isAlive()); // Energy <= 0 triggers die()
    }
}
