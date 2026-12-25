package ga.core;
import java.util.Random;

public interface ChromosomeFactory<T> { 
    Chromosome<T> create(Random rng); 
}
