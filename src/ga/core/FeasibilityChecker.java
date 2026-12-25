package ga.core;

/** User-supplied constraint check. */

public interface FeasibilityChecker<T> { 
    boolean isFeasible(Chromosome<T> c); 
}
