package model;

public interface Reproduction {
    Organism reproduce(Position spawnPosition);
    boolean canReproduce();
}