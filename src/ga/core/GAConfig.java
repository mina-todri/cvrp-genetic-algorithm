package ga.core;


public class GAConfig {
    private int populationSize = 100;
    private int offspringCount = -1; // same as population          
    private int maxGenerations = 200;
    private double crossoverRate = 0.8;       
    private double mutationRate = 0.2;       
    private int elitismCount = 2;             
    private int tournamentSize = 3;          
    private boolean maximize = true;          // true = maximize fitness, false = minimize 
    private double infeasiblePenalty = 1000000;   
    private int stagnationLimit = Integer.MAX_VALUE; // stop if no improvement for this many generations
    private Long seed = null;                 
    private boolean verbose = false;


    public GAConfig setPopulationSize(int value) {
        if (value < 2) { 
            throw new IllegalArgumentException("Invalid GA parameter: populationSize >= 2");
        }
        populationSize = value;
        return this;
    }

    public int getPopulationSize() { 
        return populationSize; 
    }

    public GAConfig setOffspringCount(int value) {
        if (value < 1) { 
            throw new IllegalArgumentException("Invalid GA parameter: offspringCount >= 1");
        }
        offspringCount = value;
        return this;
    }

    public int getOffspringCount() { 
        return offspringCount < 0 ? populationSize : offspringCount; 
    }

    public GAConfig setMaxGenerations(int value) {
        if (value < 1) { 
            throw new IllegalArgumentException("Invalid GA parameter: maxGenerations >= 1");
        }
        maxGenerations = value;
        return this;
    }
 
    public int getMaxGenerations() { 
        return maxGenerations; 
    }

    public GAConfig setCrossoverRate(double value) {
        if (value < 0 || value > 1) { 
            throw new IllegalArgumentException("Invalid GA parameter: crossoverRate in [0,1]");
        }
        crossoverRate = value;
        return this;
    }
    
    public double getCrossoverRate() { 
        return crossoverRate; 
    }

    public GAConfig setMutationRate(double value) {
        if (value < 0 || value > 1) { 
            throw new IllegalArgumentException("Invalid GA parameter: mutationRate in [0,1]");
        }
        mutationRate = value;
        return this;
    }

    public double getMutationRate() { 
        return mutationRate; 
    }

    public GAConfig setElitismCount(int value) {
        if (value < 0) { 
            throw new IllegalArgumentException("Invalid GA parameter: elitismCount >= 0");
        }
        elitismCount = value;
        return this;
    }

    public int getElitismCount() { 
        return elitismCount; 
    }

    public GAConfig setTournamentSize(int value) {
        if (value < 1) { 
            throw new IllegalArgumentException("Invalid GA parameter: tournamentSize >= 1");
        }
        tournamentSize = value;
        return this;
    }
   
    public int getTournamentSize() { 
        return tournamentSize; 
    }

    public GAConfig setMaximize(boolean bool) { 
        maximize = bool; 
        return this; 
    }
  
    public boolean isMaximize() { 
        return maximize; 
    }

    public GAConfig setInfeasiblePenalty(double value) {
        if (value < 0) { 
            throw new IllegalArgumentException("Invalid GA parameter: penalty >= 0");
        }
        infeasiblePenalty = value;
        return this;
    }

    public double getInfeasiblePenalty() { 
        return infeasiblePenalty; 
    }

    public GAConfig setStagnationLimit(int value) {
        if (value < 1) { 
            throw new IllegalArgumentException("Invalid GA parameter: stagnationLimit >= 1");
        }
        stagnationLimit = value;
        return this;
    }

    public int getStagnationLimit() { 
        return stagnationLimit; 
    }
    
    public GAConfig setSeed(Long value) { 
        seed = value; 
        return this; 
    }

    public Long getSeed() { 
        return seed; 
    }


    public GAConfig setVerbose(boolean bool) { 
        verbose = bool; 
        return this; 
    }
    
    public boolean isVerbose() { 
        return verbose; 
    }
}
