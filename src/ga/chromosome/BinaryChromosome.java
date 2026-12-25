package ga.chromosome;

import ga.core.Chromosome;
import java.util.*;

public class BinaryChromosome extends Chromosome<Boolean> {
    public BinaryChromosome(int length, Random rng) {
        super(new ArrayList<>(Collections.nCopies(length, false)));
        randomize(rng);
    }

    private BinaryChromosome(List<Boolean> genes)  { 
        super(genes);
    }

    @Override 
    public Chromosome<Boolean> copy() {
        BinaryChromosome c = new BinaryChromosome(new ArrayList<>(genes));
        copyStateTo(c);
        return c;
    }

    @Override 
    public Boolean randomGene(int i, Random rng) { 
        return rng.nextBoolean(); 
    }
}
