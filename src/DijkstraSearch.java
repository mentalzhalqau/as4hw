import java.util.*;

public class DijkstraSearch<V> extends Search<V> {
    private final Set<V> unsettledNodes;
    private final Map<V, Double> distances;
    private final WeightedGraph<V> graph;

    public DijkstraSearch(WeightedGraph<V> graph, V source) {
        super(source);
        this.unsettledNodes = new HashSet<>();
        this.distances = new HashMap<>();
        this.graph = graph;

        dijkstra();
    }

    public void dijkstra() {
        distances.put(source, 0D);
        unsettledNodes.add(source);

        while (!unsettledNodes.isEmpty()) {
            V currentNodeData = getVertexWithMinimumWeight(unsettledNodes);

            marked.add(currentNodeData);
            unsettledNodes.remove(currentNodeData);
            Vertex<V> currentVertex = graph.getVertex(currentNodeData);
            if (currentVertex == null) continue;
            for (Map.Entry<Vertex<V>, Double> neighborEntry : currentVertex.getAdjacentVertices().entrySet()) {
                V neighborData = neighborEntry.getKey().getData();
                double weight = neighborEntry.getValue();
                double newDistance = getShortestDistance(currentNodeData) + weight;

                if (getShortestDistance(neighborData) > newDistance) {
                    distances.put(neighborData, newDistance);
                    edgeTo.put(neighborData, currentNodeData);
                    unsettledNodes.add(neighborData);
                }
            }
        }
    }
    private V getVertexWithMinimumWeight(Set<V> vertices) {
        V minimum = null;
        for (V vertex : vertices) {
            if (minimum == null) {
                minimum = vertex;
                continue;
            }

            if (getShortestDistance(vertex) < getShortestDistance(minimum))
                minimum = vertex;
        }

        return minimum;
    }

    private double getShortestDistance(V destination) {
        Double d = distances.get(destination);
        return (d == null ? Double.MAX_VALUE : d);
    }
}