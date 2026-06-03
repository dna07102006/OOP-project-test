package model;

import java.util.ArrayList;
import java.util.List;

public class Grid {
    private final int width;
    private final int height;
    private final Cell[][] cells;

    public Grid(int width, int height) {
        this.width = width;
        this.height = height;
        this.cells = new Cell[width][height];
        
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                cells[x][y] = new Cell(new Position(x, y));
            }
        }
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Cell getCell(Position position) {
        if (!isValidPosition(position)) {
            return null;
        }
        return cells[position.getX()][position.getY()];
    }

    public boolean isValidPosition(Position position) {
        return position != null && 
               position.getX() >= 0 && position.getX() < width && 
               position.getY() >= 0 && position.getY() < height;
    }

    public List<Cell> getEmptyCells() {
        List<Cell> emptyCells = new ArrayList<>();
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                if (cells[x][y].isEmpty()) {
                    emptyCells.add(cells[x][y]);
                }
            }
        }
        return emptyCells;
    }

    public List<Cell> getAdjacentCells(Position position) {
        List<Cell> adjacent = new ArrayList<>();
        if (!isValidPosition(position)) {
            return adjacent;
        }

        int x = position.getX();
        int y = position.getY();

        // 8-directional movement
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0) continue;
                Position pos = new Position(x + dx, y + dy);
                if (isValidPosition(pos)) {
                    adjacent.add(getCell(pos));
                }
            }
        }
        return adjacent;
    }
}
