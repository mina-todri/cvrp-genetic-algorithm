package ga.core;
import java.util.Random;

/** Optional user-supplied repair operator that tries to turn an infeasible chromosome into a feasible one. */

public interface RepairFunction<T> { 
    void repair(Chromosome<T> c, Random rng); 
}
