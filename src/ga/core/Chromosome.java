package ga.core;

import java.util.List;
import java.util.Random;
import java.util.Collections;

public abstract class Chromosome<T> {
    protected final List<T> genes;
    private double fitness;
    private boolean feasible = true;

    protected Chromosome(List<T> genes) { 
        this.genes = genes; 
    }

    public int size() { 
        return genes.size();
    }

    public T getGene(int index) { 
        return genes.get(index); 
    }

    public void setGene(int index, T gene) { 
        genes.set(index, gene); 
    }
    public List<T> getGenes() { 
        return genes; 
    }

    // deep copy (genes + fitness + feasibility)
    // A fresh random valid value for gene i
    // True if the genes must remain a permutation (only swap/inversion/order-crossover are valid)
    public abstract Chromosome<T> copy();
    public abstract T randomGene(int index, Random rng);
    public boolean isPermutation() { 
        return false; 
    }

    public void randomize(Random rng) { 
        if(isPermutation()) { 
            Collections.shuffle(genes, rng);
        } else { 
            for (int i = 0; i < genes.size(); i++) { 
                genes.set(i, randomGene(i, rng));
            }
        }
    }

    protected void copyStateTo(Chromosome<T> other) {
        other.fitness = fitness;
        other.feasible = feasible;
    }

    public double getFitness() { 
        return fitness; 
    }

    public void setFitness(double f) { 
        this.fitness = f; 
    }

    public boolean isFeasible() { 
        return feasible; 
    }

    public void setFeasible(boolean b) { 
        this.feasible = b; 
    }

    @Override 
    public String toString() {
        return genes + " | fitness=" + fitness + (feasible ? "" : " (infeasible)");
    }
}
