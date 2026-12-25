package ga.core;

import ga.crossover.CrossoverMethod;
import ga.crossover.MultiPointCrossover;
import ga.mutation.MutationMethod;
import ga.replacement.ReplacementMethod;
import ga.selection.SelectionMethod;
import ga.selection.TournamentSelection;

import java.util.*;

/**
 * Problem-independent genetic algorithm engine.
 * The user supplies: chromosome factory, fitness function, feasibility checker (and optionally a repair operator).
 * Selection and crossover default to tournament selection and 2-point crossover; mutation and replacement
 * must be supplied with setMutation(...) and setReplacement(...).
 *
 * Infeasible-solution handling: (1) optional repair, (2) penalty added to the fitness of anything still infeasible,
 * (3) Deb's rules in comparisons: a feasible solution always beats an infeasible one.
 */
public class GeneticAlgorithm<T> {
    private final ChromosomeFactory<T> factory;
    private final FitnessFunction<T> fitnessFn;
    private final FeasibilityChecker<T> feasibility;
    private final GAConfig config;

    private RepairFunction<T> repair;
    private SelectionMethod<T> selection;
    private CrossoverMethod<T> crossover;
    private MutationMethod<T> mutation;
    private ReplacementMethod<T> replacement;
    private Random rng;

    public GeneticAlgorithm(ChromosomeFactory<T> factory, FitnessFunction<T> fitnessFn,
                            FeasibilityChecker<T> feasibility, GAConfig config) {
        this.factory = Objects.requireNonNull(factory);
        this.fitnessFn = Objects.requireNonNull(fitnessFn);
        this.feasibility = feasibility != null ? feasibility : c -> true;
        this.config = config != null ? config : new GAConfig();
    }

    public GeneticAlgorithm(ChromosomeFactory<T> factory, FitnessFunction<T> fitnessFn, FeasibilityChecker<T> feasibility) {
        this(factory, fitnessFn, feasibility, new GAConfig());
    }

    public GeneticAlgorithm<T> setRepair(RepairFunction<T> r) { 
        this.repair = r; 
        return this; 
    }

    public GeneticAlgorithm<T> setSelection(SelectionMethod<T> s) { 
        this.selection = s; 
        return this; 
    }

    public GeneticAlgorithm<T> setCrossover(CrossoverMethod<T> c) { 
        this.crossover = c; 
        return this; 
    }

    public GeneticAlgorithm<T> setMutation(MutationMethod<T> m) { 
        this.mutation = m; 
        return this; 
    }

    public GeneticAlgorithm<T> setReplacement(ReplacementMethod<T> r) { 
        this.replacement = r; 
        return this; 
    }

    public GAConfig getConfig() { 
        return config; 
    }

    public GAResult<T> run() {
        long start = System.currentTimeMillis();
        rng = config.getSeed() == null ? new Random() : new Random(config.getSeed());
        boolean max = config.isMaximize();

        if (selection == null) { 
            selection = new TournamentSelection<>(config.getTournamentSize());
        }  

        if (crossover == null) { 
            crossover = new MultiPointCrossover<>(2);
        }

        if (mutation == null) {
            throw new IllegalStateException("No mutation method set: call setMutation(...)"); 
        }

        if (replacement == null) {
            throw new IllegalStateException("No replacement method set: call setReplacement(...)");
        }

        List<Chromosome<T>> population = new ArrayList<>();
        for (int i = 0; i < config.getPopulationSize(); i++) {
            Chromosome<T> c = factory.create(rng);
            evaluate(c);
            population.add(c);
        }

        Chromosome<T> best = bestOf(population, max).copy();
        List<Double> history = new ArrayList<>();
        int stagnant = 0;
        int gen;

        for (gen = 1; gen <= config.getMaxGenerations(); gen++) {
            List<Chromosome<T>> offspring = new ArrayList<>();

            while (offspring.size() < config.getOffspringCount()) {
                List<Chromosome<T>> parents = selection.select(population, 2, max, rng);
                Chromosome<T> p1 = parents.get(0), p2 = parents.get(1);
                List<Chromosome<T>> children;

                if (rng.nextDouble() < config.getCrossoverRate()) { 
                    children = crossover.crossover(p1, p2, rng);
                }
                else { 
                    children = new ArrayList<>(List.of(p1.copy(), p2.copy()));
                }

                for (Chromosome<T> child : children) {
                    if (offspring.size() >= config.getOffspringCount()) { 
                        break;
                    }

                    if (rng.nextDouble() < config.getMutationRate()) { 
                        mutation.mutate(child, rng, gen, config.getMaxGenerations());
                    }
                    evaluate(child);
                    offspring.add(child);
                }
            }

            population = replacement.replace(population, offspring, max, rng);

            Chromosome<T> genBest = bestOf(population, max);
            if (FitnessUtil.better(genBest, best, max)) { 
                best = genBest.copy(); 
                stagnant = 0; 
            }
            else { 
                stagnant++;
            }

            history.add(best.getFitness());

            if (config.isVerbose() && (gen % 10 == 0 || gen == 1)) {
                System.out.printf("Gen %4d | best = %.6f%s%n", gen, best.getFitness(), best.isFeasible() ? "" : " (infeasible)");
            }

            if (stagnant >= config.getStagnationLimit()) { 
                break;
            }
        }
        return new GAResult<>(best, history, Math.min(gen, config.getMaxGenerations()), System.currentTimeMillis() - start);
    }

    // Repair (if given) feasibility check
    // setfitness 
    // penalty if still infeasible
    private void evaluate(Chromosome<T> c) {
        if (repair != null && !feasibility.isFeasible(c)) { 
            repair.repair(c, rng);
        }

        boolean ok = feasibility.isFeasible(c);
        double raw = fitnessFn.evaluate(c);
        c.setFeasible(ok);
        c.setFitness(ok ? raw : raw + (config.isMaximize() ? -1 : 1) * config.getInfeasiblePenalty());
    }

    private Chromosome<T> bestOf(List<Chromosome<T>> pop, boolean max) {
        Chromosome<T> b = pop.get(0);
        for (Chromosome<T> c : pop) { 
            if (FitnessUtil.better(c, b, max)) { 
                b = c;
            }
        }
        return b;
    }
}
