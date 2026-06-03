package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CarnivoreTest {

    @Test
    void testFindFoodSetsTarget() {
        Ecosystem eco = new Ecosystem(new SimulationConfig(100, new java.util.HashMap<>()));
        AnimalConfig config = new AnimalConfig(0.01, 0.05, 1.0, 100, 1, 1.0);
        
        Carnivore carnivore = new Carnivore(new Position(5,5), config);
        eco.addOrganism(carnivore);
        
        Herbivore prey = new Herbivore(new Position(8,5), config);
        eco.addOrganism(prey);
        
        carnivore.findFood(eco); // Should detect prey at (8,5) since vision is 4
        
        assertNotNull(carnivore.getTarget());
        assertEquals(new Position(8,5), carnivore.getTarget());
    }

    @Test
    void testFindFoodEatsWhenAdjacent() {
        Ecosystem eco = new Ecosystem(new SimulationConfig(100, new java.util.HashMap<>()));
        AnimalConfig config = new AnimalConfig(0.01, 0.05, 1.0, 100, 1, 1.0);
        
        Carnivore carnivore = new Carnivore(new Position(5,5), config);
        eco.addOrganism(carnivore);
        
        Herbivore prey = new Herbivore(new Position(6,5), config);
        eco.addOrganism(prey);
        
        carnivore.findFood(eco); // Adjacency check should eat it directly
        
        assertFalse(prey.isAlive());
        assertNull(carnivore.getTarget());
    }
}
