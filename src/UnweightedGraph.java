import java.util.*;

public class UnweightedGraph<V> {
    private final boolean undirected;
    private final Map<V, Vertex<V>> vertices = new HashMap<>();

    public UnweightedGraph(boolean undirected) {
        this.undirected = undirected;
    }

    public void addVertex(V data) {
        vertices.putIfAbsent(data, new Vertex<>(data));
    }

    public void addEdge(V sourceData, V destData) {
        addVertex(sourceData);
        addVertex(destData);

        Vertex<V> source = vertices.get(sourceData);
        Vertex<V> dest = vertices.get(destData);

        source.addAdjacentVertex(dest, 1.0);
        if (undirected) {
            dest.addAdjacentVertex(source, 1.0);
        }
    }

    public List<V> adjacencyList(V data) {
        Vertex<V> v = vertices.get(data);
        if (v == null) return null;

        List<V> neighbors = new ArrayList<>();
        for (Vertex<V> neighbor : v.getAdjacentVertices().keySet()) {
            neighbors.add(neighbor.getData());
        }
        return neighbors;
    }

    public boolean hasVertex(V data) {
        return vertices.containsKey(data);
    }
}