package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    @Test
    void testPositionCreation() {
        Position pos = new Position(5, 10);
        assertEquals(5, pos.getX());
        assertEquals(10, pos.getY());
    }

    @Test
    void testSetters() {
        Position pos = new Position();
        pos.setX(15);
        pos.setY(20);
        assertEquals(15, pos.getX());
        assertEquals(20, pos.getY());
    }
}
