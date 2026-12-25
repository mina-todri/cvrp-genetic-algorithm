# Capacitated Vehicle Routing with a Genetic Algorithm

An academic team project that applies a configurable genetic algorithm to a vehicle-routing problem with capacity constraints. An integer chromosome represents a permutation of customers. The route decoder splits the sequence into routes, the feasibility check enforces the available vehicles and capacity, and fitness measures total route distance.

The Java implementation uses tournament selection, order crossover, swap mutation and generational replacement. It seeks a feasible low-distance solution. Results vary by run.

## Run

Use JDK 17 or later. In PowerShell:

```powershell
$sources = Get-ChildItem -Recurse src -Filter *.java | ForEach-Object FullName
javac -d out $sources
java -cp out cvrp.CVRPMain
```

The CLI uses the sample instance in CVRPData, based on the Google OR-Tools CVRP example.
