package cvrp;

import ga.core.Chromosome;
import ga.core.FeasibilityChecker;
import java.util.List;

public class CVRPFeasibilityChecker implements FeasibilityChecker<Integer> {
    private final CVRPData data;
    private final CVRPDecoder decoder;

    public CVRPFeasibilityChecker(CVRPData data) {
        this.data = data;
        this.decoder = new CVRPDecoder(data);
    }

    @Override
    public boolean isFeasible(Chromosome<Integer> chromosome) {
        List<List<Integer>> routes = decoder.decode(chromosome);

        if (routes.size() > data.getVehicleCount()) {
            return false;
        }

        for (List<Integer> route : routes) {
            if (decoder.routeLoad(route) > data.getCapacity()) {
                return false;
            }
        }
        return true;
    }
}
