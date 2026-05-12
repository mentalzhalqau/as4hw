import java.util.*;

public abstract class Search<V> {
    protected Set<V> marked = new HashSet<>();
    protected Map<V, V> edgeTo = new HashMap<>();
    protected final V source;

    public Search(V source) {
        this.source = source;
    }

    public boolean hasPathTo(V v) {
        return marked.contains(v);
    }

    public Iterable<V> pathTo(V v) {
        if (!hasPathTo(v)) return null;
        LinkedList<V> path = new LinkedList<>();
        for (V i = v; i != null && !i.equals(source); i = edgeTo.get(i)) {
            path.push(i);
        }
        path.push(source);
        return path;
    }
}