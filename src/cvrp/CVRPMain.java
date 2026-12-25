package cvrp;

import ga.chromosome.IntegerChromosome;
import ga.core.Chromosome;
import ga.core.GAConfig;
import ga.core.GAResult;
import ga.core.GeneticAlgorithm;
import ga.crossover.OrderCrossover;
import ga.mutation.SwapMutation;
import ga.replacement.GenerationalReplacement;
import ga.selection.TournamentSelection;
import java.util.List;

public class CVRPMain {

    public static void main(String[] args) {
        CVRPData data = CVRPData.googleExample();
        CVRPDecoder decoder = new CVRPDecoder(data);

        GAConfig config = new GAConfig()
            .setPopulationSize(300)
            .setMaxGenerations(2000)
            .setCrossoverRate(0.8)
            .setMutationRate(0.3)
            .setMaximize(false);

        GeneticAlgorithm<Integer> ga = new GeneticAlgorithm<>(
            rng -> IntegerChromosome.permutation(data.getCustomerCount(), 1, rng),
            new CVRPFitness(data),
            new CVRPFeasibilityChecker(data),
            config);

        ga.setSelection(new TournamentSelection<>(3))
          .setCrossover(new OrderCrossover<>())
          .setMutation(new SwapMutation<>())
          .setReplacement(new GenerationalReplacement<>(2));

        GAResult<Integer> result = ga.run();

        if (!result.best.isFeasible()) {
            System.out.println("No feasible solution was found.");
        }
        printSolution(data, decoder, result.best);
    }

    private static void printSolution(CVRPData data, CVRPDecoder decoder, Chromosome<Integer> best) {
        List<List<Integer>> routes = decoder.decode(best);

        int totalDistance = 0;
        int totalLoad = 0;
        StringBuilder text = new StringBuilder();

        for (int vehicle = 0; vehicle < Math.max(routes.size(), data.getVehicleCount()); vehicle++) {
            List<Integer> route = vehicle < routes.size() ? routes.get(vehicle) : List.of();

            text.append("Route for vehicle ").append(vehicle).append(":\n");
            text.append(" 0 Load(0)");
            int load = 0;
            for (int customer : route) {
                text.append(" -> ").append(customer).append(" Load(").append(load).append(")");
                load += data.demand(customer);
            }
            text.append(" -> 0 Load(").append(load).append(")\n");

            int distance = decoder.routeDistance(route);
            text.append("Distance of the route: ").append(distance).append("m\n");
            text.append("Load of the route: ").append(load).append("\n\n");
            totalDistance += distance;
            totalLoad += load;
        }

        System.out.println("Objective: " + totalDistance);
        System.out.print(text);
        System.out.println("Total Distance of all routes: " + totalDistance + "m");
        System.out.println("Total Load of all routes: " + totalLoad);
    }
}
