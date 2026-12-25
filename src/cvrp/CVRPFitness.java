package cvrp;

import ga.core.Chromosome;
import ga.core.FitnessFunction;
import java.util.List;

public class CVRPFitness implements FitnessFunction<Integer> {
    private final CVRPDecoder decoder;

    public CVRPFitness(CVRPData data) {
        this.decoder = new CVRPDecoder(data);
    }

    @Override
    public double evaluate(Chromosome<Integer> chromosome) {
        double totalDistance = 0;

        for (List<Integer> route : decoder.decode(chromosome)) {
            totalDistance += decoder.routeDistance(route);
        }
        return totalDistance;
    }
}
