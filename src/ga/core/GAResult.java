package ga.core;

import java.util.List;

public class GAResult<T> {
    public final Chromosome<T> best;
    public final List<Double> bestFitnessHistory;
    public final int generations;
    public final long elapsedMillis;

    public GAResult(Chromosome<T> best, List<Double> history, int generations, long elapsedMillis) {
        this.best = best; 
        this.bestFitnessHistory = history;
        this.generations = generations; 
        this.elapsedMillis = elapsedMillis;
    }
}
