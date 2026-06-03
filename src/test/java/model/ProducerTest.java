package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProducerTest {

    @Test
    void testPhotosynthesisAndBeEaten() {
        ProducerConfig config = new ProducerConfig(0.01, 0.05, 1.0, 100, 10.0, 5);
        Producer p = new Producer(new Position(0,0), config);
        
        assertEquals(50.0, p.getEnergy()); // initialized to carryingCapacity * 0.5
        
        p.act(null); // photosynthesize
        assertEquals(60.0, p.getEnergy());
        
        Organism offspring = p.createOffspring(new Position(1,1));
        assertNotNull(offspring);
        assertTrue(offspring instanceof Producer);
        
        // Setup eater
        Animal eater = new Herbivore(new Position(0,0), new AnimalConfig(0.01, 0.05, 1.0, 200, 1, 1.0));
        eater.setEnergy(10);
        p.beEaten(eater);
        
        assertFalse(p.isAlive());
        // 10 + 60 * 0.1 = 16.0
        assertEquals(16.0, eater.getEnergy(), 0.01);
    }
}
