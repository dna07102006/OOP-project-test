package model;

import java.util.Random;

public class ExtinctionScenario extends Scenario {

    public ExtinctionScenario() {
        super("Extinction Scenario", "Massive predator population quickly decimates the prey.");
    }

    @Override
    public void setup(Ecosystem ecosystem) {
        Random random = new Random();
        int width = ecosystem.getGrid().getWidth();
        int height = ecosystem.getGrid().getHeight();

        ProducerConfig prodConfig = new ProducerConfig(0.01, 0.02, 0.8, 10, 0.3, 15);
        AnimalConfig herbConfig = new AnimalConfig(0.05, 0.1, 0.5, 10, 2, 0.2);
        AnimalConfig carnConfig = new AnimalConfig(0.02, 0.05, 0.4, 20, 4, 0.5);

        // Very few prey, lots of predators
        for (int i = 0; i < 50; i++) {
            ecosystem.addOrganism(new Producer(new Position(random.nextInt(width), random.nextInt(height)), prodConfig));
        }
        for (int i = 0; i < 5; i++) {
            ecosystem.addOrganism(new Herbivore(new Position(random.nextInt(width), random.nextInt(height)), herbConfig));
        }
        for (int i = 0; i < 30; i++) {
            ecosystem.addOrganism(new Carnivore(new Position(random.nextInt(width), random.nextInt(height)), carnConfig));
        }
    }
}
