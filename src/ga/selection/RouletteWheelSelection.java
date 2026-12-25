package ga.selection;

import ga.core.Chromosome;
import java.util.*;

public class RouletteWheelSelection<T> implements SelectionMethod<T> {

    @Override
    public List<Chromosome<T>> select(List<Chromosome<T>> population, int count,
                                      boolean maximize, Random rng) {
        int populationSize = population.size();
        double minFitness = Double.POSITIVE_INFINITY;
        double maxFitness = Double.NEGATIVE_INFINITY;
        boolean anyFeasible = false;

        // Fitness range of feasible chromosomes only
        for (Chromosome<T> chromosome : population) {
            if (chromosome.isFeasible()) {
                anyFeasible = true;
                minFitness = Math.min(minFitness, chromosome.getFitness());
                maxFitness = Math.max(maxFitness, chromosome.getFitness());
            }
        }

        // cumulativeWeights[i] = sum of weights of chromosomes 0..i
        double[] cumulativeWeights = new double[populationSize];
        double totalWeight = 0;

        if (!anyFeasible) {
            // Nobody is feasible: give everyone an equal slice
            for (int i = 0; i < populationSize; i++) {
                totalWeight += 1;
                cumulativeWeights[i] = totalWeight;
            }
        } else {
            // Small extra weight so the worst feasible chromosome still has a chance
            double epsilon = 0.01 * (maxFitness - minFitness) + 1e-9;

            for (int i = 0; i < populationSize; i++) {
                Chromosome<T> chromosome = population.get(i);
                double weight = 0;

                if (chromosome.isFeasible()) {
                    double shifted = maximize ? chromosome.getFitness() - minFitness : maxFitness - chromosome.getFitness();
                    weight = shifted + epsilon;
                }

                totalWeight += weight;
                cumulativeWeights[i] = totalWeight;
            }
        }

        List<Chromosome<T>> selected = new ArrayList<>(count);
        for (int spin = 0; spin < count; spin++) {

            double pointer = rng.nextDouble() * totalWeight;
            int selectedIndex = 0;

            while (selectedIndex < populationSize - 1 && cumulativeWeights[selectedIndex] < pointer) {
                selectedIndex++;
            }

            selected.add(population.get(selectedIndex));
        }
        return selected;
    }
}
