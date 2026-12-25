package ga.crossover;

import ga.core.Chromosome;
import java.util.*;


public class OrderCrossover<T> implements CrossoverMethod<T> {
    @Override
    public List<Chromosome<T>> crossover(Chromosome<T> parent1, Chromosome<T> parent2, Random rng) {
        if (!parent1.isPermutation()) { 
            throw new IllegalArgumentException("OrderCrossover requires a permutation chromosome");
        }

        int geneCount = parent1.size();
        int sliceStart = rng.nextInt(geneCount);
        int sliceEnd = rng.nextInt(geneCount);

        if (sliceStart > sliceEnd) { 
            int temp = sliceStart; 
            sliceStart = sliceEnd; 
            sliceEnd = temp; 
        }
        return new ArrayList<>(List.of(build(parent1, parent2, sliceStart, sliceEnd), build(parent2, parent1, sliceStart, sliceEnd)));
    }

    private Chromosome<T> build(Chromosome<T> keptParent, Chromosome<T> fillParent, int sliceStart, int sliceEnd) {
        int geneCount = keptParent.size();
        Chromosome<T> child = keptParent.copy();
        Set<T> keptGenes = new HashSet<>();

        for (int i = sliceStart; i <= sliceEnd; i++) { 
            keptGenes.add(keptParent.getGene(i)); 
        }

        int writeIndex = (sliceEnd + 1) % geneCount;
        for (int j = 0; j < geneCount; j++) {
            T gene = fillParent.getGene((sliceEnd + 1 + j) % geneCount);

            if (!keptGenes.contains(gene)) { 
                child.setGene(writeIndex, gene); writeIndex = (writeIndex + 1) % geneCount; 
            }
        }
        return child;
    }
}
