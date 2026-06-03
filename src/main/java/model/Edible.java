package model;

public interface Edible {
    double getNutritionalValue();
    void beEaten(Organism eater);
}