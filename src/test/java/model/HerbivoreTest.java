package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HerbivoreTest {

    @Test
    void testFindFood() {
        Ecosystem eco = new Ecosystem(new SimulationConfig(100, new java.util.HashMap<>()));
        AnimalConfig config = new AnimalConfig(0.01, 0.05, 1.0, 100, 1, 1.0);
        Herbivore herbivore = new Herbivore(new Position(5,5), config);
        eco.addOrganism(herbivore);
        
        ProducerConfig pConfig = new ProducerConfig(0.01, 0.05, 1.0, 100, 10.0, 5);
        Producer producer = new Producer(new Position(6,5), pConfig);
        eco.addOrganism(producer);
        
        double initialEnergy = herbivore.getEnergy();
        
        herbivore.findFood(eco);
        
        assertFalse(producer.isAlive()); // producer was eaten
        assertTrue(herbivore.getEnergy() > initialEnergy); // gained energy
    }
}
