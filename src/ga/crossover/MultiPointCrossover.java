package ga.crossover;

import ga.core.Chromosome;
import java.util.*;

public class MultiPointCrossover<T> implements CrossoverMethod<T> {
    private final int cutPointCount;
    public MultiPointCrossover(int cutPointCount) { 
        this.cutPointCount = Math.max(1, cutPointCount); 
    }

    @Override
    public List<Chromosome<T>> crossover(Chromosome<T> parent1, Chromosome<T> parent2, Random rng) {
        int geneCount = parent1.size();
        Chromosome<T> child1 = parent1.copy();
        Chromosome<T> child2 = parent2.copy();

        if (geneCount >= 2) {
            int cutsToUser = Math.min(cutPointCount, geneCount - 1);
            TreeSet<Integer> cutPositions = new TreeSet<>();

            while (cutPositions.size() < cutsToUser) { 
                cutPositions.add(1 + rng.nextInt(geneCount - 1));
            }

            boolean swap = false;

            for (int geneIndex = 0; geneIndex < geneCount; geneIndex++) {
                if (cutPositions.contains(geneIndex)) { 
                    swap = !swap;
                }

                if (swap) { 
                    child1.setGene(geneIndex, parent2.getGene(geneIndex)); 
                    child2.setGene(geneIndex, parent1.getGene(geneIndex)); 
                }
            }
        }
        return new ArrayList<>(List.of(child1, child2));
    }
}
