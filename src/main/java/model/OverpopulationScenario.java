package model;

import java.util.Random;

public class OverpopulationScenario extends Scenario {

    public OverpopulationScenario() {
        super("Overpopulation Scenario", "Massive herbivore population with no predators.");
    }

    @Override
    public void setup(Ecosystem ecosystem) {
        Random random = new Random();
        int width = ecosystem.getGrid().getWidth();
        int height = ecosystem.getGrid().getHeight();

        ProducerConfig prodConfig = new ProducerConfig(0.01, 0.02, 0.8, 10, 0.3, 15);
        AnimalConfig herbConfig = new AnimalConfig(0.01, 0.2, 0.6, 10, 2, 0.1); 

        // Tons of herbivores
        for (int i = 0; i < 20; i++) {
            ecosystem.addOrganism(new Producer(new Position(random.nextInt(width), random.nextInt(height)), prodConfig));
        }
        for (int i = 0; i < 50; i++) {
            ecosystem.addOrganism(new Herbivore(new Position(random.nextInt(width), random.nextInt(height)), herbConfig));
        }
        // No carnivores
    }
}
