package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CellTest {

    @Test
    void testCellInitialization() {
        Position pos = new Position(1, 1);
        Cell cell = new Cell(pos);
        
        assertEquals(pos, cell.getPosition());
        assertTrue(cell.isEmpty());
        assertEquals(0, cell.getOrganisms().size());
    }

    @Test
    void testAddRemoveOrganism() {
        Cell cell = new Cell(new Position(0, 0));
        
        // Use an anonymous subclass of Organism for testing
        Organism org = new Organism(new Position(1, 1), 10, 100) {
            @Override
            public void act(Ecosystem eco) {}
            @Override
            public Organism createOffspring(Position p) { return null; }
        };
        
        cell.addOrganism(org);
        assertFalse(cell.isEmpty());
        assertEquals(1, cell.getOrganisms().size());
        
        cell.removeOrganism(org);
        assertTrue(cell.isEmpty());
        assertEquals(0, cell.getOrganisms().size());
    }
}
