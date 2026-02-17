package algorithms;

import java.util.*;

//Immutable edge
public record Edge(String to, double weight)
{
    public Edge
    {
        if (weight < 0) throw new IllegalArgumentException("Dijkstra requires non-negative weights.");
    }
}

//Simple adjacency-list weighted graph
public class Graph
{
    private final Map<String, List<Edge>> adj = new HashMap<>();

    public void addNode(String id)
    {
        adj.computeIfAbsent(id, k -> new ArrayList<>());
    }

    public void addUndirectedEdge(String a, String b, double weight)
    {
        addDirectedEdge(a, b, weight);
        addDirectedEdge(b, a, weight);
    }

    public void addDirectedEdge(String from, String to, double weight)
    {
        addNode(from);
        addNode(to);
        adj.get(from).add(new Edge(to, weight));
    }

    public List<Edge> neighbors(String id)
    {
        return adj.getOrDefault(id, List.of());
    }

    public Set<String> nodes()
    {
        return adj.keySet();
    }
}
