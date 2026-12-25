package ga.core;

import java.util.Comparator;

public final class FitnessUtil {
    private FitnessUtil() {}

    public static <T> boolean better(Chromosome<T> a, Chromosome<T> b, boolean maximize) {
        if (a.isFeasible() != b.isFeasible()) { 
            return a.isFeasible();
        }

        return maximize ? a.getFitness() > b.getFitness() : a.getFitness() < b.getFitness();
    }

    public static <T> Comparator<Chromosome<T>> bestFirst(boolean maximize) {
        return (a, b) -> better(a, b, maximize) ? -1 : (better(b, a, maximize) ? 1 : 0);
    }
}
