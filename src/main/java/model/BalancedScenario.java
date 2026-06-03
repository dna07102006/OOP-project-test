package model;

import java.util.Random;

public class BalancedScenario extends Scenario {

    public BalancedScenario() {
        super("Balanced Scenario", "A stable ecosystem with a healthy mix of producers, herbivores, and carnivores.");
    }

    @Override
    public void setup(Ecosystem ecosystem) {
        Random random = new Random();
        int width = ecosystem.getGrid().getWidth();
        int height = ecosystem.getGrid().getHeight();

        // Slow down producers significantly (lower photosynthesis rate so they take longer to reach reproduction threshold)
        ProducerConfig prodConfig = new ProducerConfig(0.01, 0.02, 0.8, 10, 0.3, 15);
        
        // Make animals reproduce faster by lowering carrying capacity (max energy threshold is lower) and action cost
        AnimalConfig herbConfig = new AnimalConfig(0.05, 0.1, 0.5, 10, 2, 0.2);
        AnimalConfig carnConfig = new AnimalConfig(0.05, 0.05, 0.4, 20, 4, 0.5); 

        // Balanced amounts
        for (int i = 0; i < 100; i++) {
            ecosystem.addOrganism(new Producer(new Position(random.nextInt(width), random.nextInt(height)), prodConfig));
        }
        for (int i = 0; i < 30; i++) {
            ecosystem.addOrganism(new Herbivore(new Position(random.nextInt(width), random.nextInt(height)), herbConfig));
        }
        for (int i = 0; i < 5; i++) {
            ecosystem.addOrganism(new Carnivore(new Position(random.nextInt(width), random.nextInt(height)), carnConfig));
        }
    }
}
