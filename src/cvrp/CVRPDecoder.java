package cvrp;

import ga.core.Chromosome;
import java.util.ArrayList;
import java.util.List;

public class CVRPDecoder {
    private final CVRPData data;

    public CVRPDecoder(CVRPData data) {
        this.data = data;
    }

    // splits the customer order into routes, a new vehicle starts when the capacity is full
    public List<List<Integer>> decode(Chromosome<Integer> chromosome) {
        List<List<Integer>> routes = new ArrayList<>();
        List<Integer> currentRoute = new ArrayList<>();
        int currentLoad = 0;

        for (int i = 0; i < chromosome.size(); i++) {
            int customer = chromosome.getGene(i);
            int demand = data.demand(customer);

            if (currentLoad + demand > data.getCapacity() && !currentRoute.isEmpty()) {
                routes.add(currentRoute);
                currentRoute = new ArrayList<>();
                currentLoad = 0;
            }

            currentRoute.add(customer);
            currentLoad += demand;
        }

        if (!currentRoute.isEmpty()) {
            routes.add(currentRoute);
        }
        return routes;
    }

    public int routeLoad(List<Integer> route) {
        int load = 0;
        for (int customer : route) {
            load += data.demand(customer);
        }
        return load;
    }

    public int routeDistance(List<Integer> route) {
        int total = 0;
        int previous = data.getDepot();

        for (int customer : route) {
            total += data.distance(previous, customer);
            previous = customer;
        }
        return total + data.distance(previous, data.getDepot());
    }
}
