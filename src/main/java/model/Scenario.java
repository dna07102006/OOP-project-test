package model;

public abstract class Scenario {
    protected String name;
    protected String description;

    public Scenario(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public abstract void setup(Ecosystem ecosystem);
}
