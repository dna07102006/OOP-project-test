package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GridTest {

    @Test
    void testGridInitialization() {
        Grid grid = new Grid(10, 20);
        assertEquals(10, grid.getWidth());
        assertEquals(20, grid.getHeight());
        
        Cell cell = grid.getCell(new Position(5, 5));
        assertNotNull(cell);
        assertEquals(5, cell.getPosition().getX());
        assertEquals(5, cell.getPosition().getY());
    }

    @Test
    void testInvalidPosition() {
        Grid grid = new Grid(10, 10);
        
        assertFalse(grid.isValidPosition(new Position(-1, 5)));
        assertFalse(grid.isValidPosition(new Position(5, -1)));
        assertFalse(grid.isValidPosition(new Position(10, 5)));
        assertFalse(grid.isValidPosition(new Position(5, 10)));
        assertTrue(grid.isValidPosition(new Position(0, 0)));
        assertTrue(grid.isValidPosition(new Position(9, 9)));
        
        assertNull(grid.getCell(new Position(-1, -1)));
    }

    @Test
    void testGetAdjacentCells() {
        Grid grid = new Grid(10, 10);
        
        // Middle cell should have 8 adjacent cells
        assertEquals(8, grid.getAdjacentCells(new Position(5, 5)).size());
        
        // Corner cell should have 3 adjacent cells
        assertEquals(3, grid.getAdjacentCells(new Position(0, 0)).size());
        
        // Edge cell should have 5 adjacent cells
        assertEquals(5, grid.getAdjacentCells(new Position(0, 5)).size());
    }
}
