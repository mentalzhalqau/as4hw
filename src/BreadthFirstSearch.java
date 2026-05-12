import java.util.*;

public class BreadthFirstSearch<V> extends Search<V> {

    public BreadthFirstSearch(UnweightedGraph<V> graph, V source) {
        super(source);
        bfs(graph, source);
    }

    private void bfs(UnweightedGraph<V> graph, V startNode) {
        Queue<V> queue = new LinkedList<>();

        marked.add(startNode);
        queue.add(startNode);

        while (!queue.isEmpty()) {
            V v = queue.poll();

            for (V neighbor : graph.adjacencyList(v)) {
                if (!marked.contains(neighbor)) {
                    marked.add(neighbor);
                    edgeTo.put(neighbor, v);
                    queue.add(neighbor);
                }
            }
        }
    }
}