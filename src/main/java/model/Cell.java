package model;

import java.util.ArrayList;
import java.util.List;

public class Cell {
    private final Position position;
    private final List<Organism> organisms;

    public Cell(Position position) {
        this.position = position;
        this.organisms = new ArrayList<>();
    }

    public Position getPosition() {
        return position;
    }

    public List<Organism> getOrganisms() {
        return organisms;
    }

    public void addOrganism(Organism organism) {
        organisms.add(organism);
    }

    public void removeOrganism(Organism organism) {
        organisms.remove(organism);
    }

    public boolean isEmpty() {
        return organisms.isEmpty();
    }
}
