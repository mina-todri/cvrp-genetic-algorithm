package ga.chromosome;

import ga.core.Chromosome;
import java.util.*;


public class IntegerChromosome extends Chromosome<Integer> {
    private final int low;
    private final int high;
    private final boolean permutation;

    private IntegerChromosome(List<Integer> genes, int low, int high, boolean permutation) {
        super(genes); 
        this.low = low; 
        this.high = high; 
        this.permutation = permutation;
    }

    public static IntegerChromosome ofRange(int length, int low, int high, Random rng) {
        if (low > high) { 
            throw new IllegalArgumentException("low > high");
        }

        IntegerChromosome c = new IntegerChromosome(new ArrayList<>(Collections.nCopies(length, low)), low, high, false);
        c.randomize(rng);
        return c;
    }

    public static IntegerChromosome permutation(int length, int startValue, Random rng) {
        List<Integer> g = new ArrayList<>();
        for (int i = 0; i < length; i++) { 
            g.add(startValue + i);
        }
        
        IntegerChromosome c = new IntegerChromosome(g, startValue, startValue + length - 1, true);
        c.randomize(rng);
        return c;
    }

    @Override 
    public void randomize(Random rng) {
        if (permutation) { 
            Collections.shuffle(genes, rng);
        } else { 
            super.randomize(rng);
        } 
    }

    @Override 
    public Chromosome<Integer> copy() {
        IntegerChromosome c = new IntegerChromosome(new ArrayList<>(genes), low, high, permutation);
        copyStateTo(c);
        return c;
    }

    @Override 
    public Integer randomGene(int i, Random rng) { 
        return low + rng.nextInt(high - low + 1); 
    }

    @Override 
    public boolean isPermutation() { 
        return permutation; 
    }

    public int getLow()  { 
        return low; 
    }

    public int getHigh() { 
        return high; 
    }
}
