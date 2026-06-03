package model;

public class Producer extends Organism implements Edible {
    private double photosynthesisRate;
    private ProducerConfig config;

    public Producer(Position position, ProducerConfig config) {
        super(position, config.getCarryingCapacity() * 0.5, config.getCarryingCapacity());
        this.photosynthesisRate = config.getPhotosynthesisRate();
        this.config = config;
        setReproductionStrategy(new ScatteredSpawn(this));
    }

    @Override
    public void act(Ecosystem eco) {
        if (getReproductionStrategy() instanceof ScatteredSpawn) {
            ((ScatteredSpawn) getReproductionStrategy()).setGrid(eco.getGrid());
        }
        photosynthesize();
    }

    public void photosynthesize() {
        gainEnergy(photosynthesisRate);
    }

    @Override
    public double getNutritionalValue() {
        return getEnergy() * Organism.ENERGY_TRANSFER_RATE;
    }

    @Override
    public void beEaten(Organism eater) {
        eater.gainEnergy(getNutritionalValue());
        die();
    }

    @Override
    public Organism createOffspring(Position p) {
        return new Producer(p, this.config);
    }
}
