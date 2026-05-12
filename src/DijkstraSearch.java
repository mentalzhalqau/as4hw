import java.util.*;

public class DijkstraSearch<V> extends Search<V> {
    private final Map<V, Double> distances = new HashMap<>();
    private final PriorityQueue<V> queue = new PriorityQueue<>(Comparator.comparingDouble(this::getShortestDistance));

    public DijkstraSearch(WeightedGraph<V> graph, V source) {
        super(source);
        for (Vertex<V> v : graph.getVertices()) {
            distances.put(v.getData(), Double.MAX_VALUE);
        }
        distances.put(source, 0.0);
        queue.add(source);

        runDijkstra(graph);
    }

    private void runDijkstra(WeightedGraph<V> graph) {
        while (!queue.isEmpty()) {
            V currentData = queue.poll();
            marked.add(currentData);

            Vertex<V> currentVertex = graph.getVertex(currentData);
            for (Map.Entry<Vertex<V>, Double> neighborEntry : currentVertex.getAdjacentVertices().entrySet()) {
                V neighborData = neighborEntry.getKey().getData();
                double weight = neighborEntry.getValue();
                double newDist = getShortestDistance(currentData) + weight;

                if (newDist < getShortestDistance(neighborData)) {
                    distances.put(neighborData, newDist);
                    edgeTo.put(neighborData, currentData);
                    queue.add(neighborData);
                }
            }
        }
    }

    private double getShortestDistance(V destination) {
        return distances.getOrDefault(destination, Double.MAX_VALUE);
    }
}