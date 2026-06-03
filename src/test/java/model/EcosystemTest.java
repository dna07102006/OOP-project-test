package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EcosystemTest {

    @Test
    void testTickAndStatistics() {
        Ecosystem eco = new Ecosystem(new SimulationConfig(100, new java.util.HashMap<>()));
        
        ProducerConfig pConfig = new ProducerConfig(0.01, 0.05, 1.0, 100, 10.0, 5);
        Producer producer = new Producer(new Position(5,5), pConfig);
        producer.setEnergy(100.0); // Enough to spawn
        
        eco.addOrganism(producer);
        
        assertEquals(1, eco.getPopulationCount(TrophicLevel.PRODUCER));
        assertEquals(100.0, eco.getTotalEnergy(TrophicLevel.PRODUCER));
        
        eco.tick(); // Producer acts (photosynthesis) + reproduces
        
        // After tick: 
        // 1. Photosynthesize: gains 10 -> capped at 100
        // 2. Reproduce: costs 50 -> goes to 50. Spawns 1 offspring.
        
        assertEquals(2, eco.getPopulationCount(TrophicLevel.PRODUCER));
        assertEquals(0, eco.getPopulationCount(TrophicLevel.HERBIVORE));
        
        // Parent: 50. Offspring: 50
        assertEquals(100.0, eco.getTotalEnergy(TrophicLevel.PRODUCER), 0.01);
    }
}
