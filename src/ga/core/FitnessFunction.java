package ga.core;

/** User-supplied objective function. */
public interface FitnessFunction<T> { 
    double evaluate(Chromosome<T> c); 
}
