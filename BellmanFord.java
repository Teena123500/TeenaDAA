import java.util.*;

class Edge 
{
    int src, dest, weight;
    Edge(int s, int d, int w) 
    {
        src = s;
        dest = d;
        weight = w;
    }
}

public class BellmanFord 
{
    static void bellmanFord(List<Edge> edges, int V, int start) 
    {
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[start] = 0;

        for (int i = 1; i < V; i++) 
        {
            for (Edge e : edges) 
            {
                if (dist[e.src] != Integer.MAX_VALUE && dist[e.src] + e.weight < dist[e.dest]) 
                {
                    dist[e.dest] = dist[e.src] + e.weight;
                }
            }
        }

        for (Edge e : edges) 
        {
            if (dist[e.src] != Integer.MAX_VALUE && dist[e.src] + e.weight < dist[e.dest]) 
            {
                System.out.println("Graph contains negative weight cycle!");
                return;
            }
        }

     
        System.out.println("Vertex \t Distance from Source");
        for (int i = 0; i < V; i++) 
        {
            System.out.println(i + "\t\t" + (dist[i] == Integer.MAX_VALUE ? "INF" : dist[i]));
        }
    }

    public static void main(String[] args) 
    {
        int V = 11;
        List<Edge> edges = new ArrayList<>();

        // Add edges (Example graph)
        edges.add(new Edge(0, 1, 6));
        edges.add(new Edge(0, 2, 5));
        edges.add(new Edge(0, 3, 5));
        edges.add(new Edge(1, 4, -1));
        edges.add(new Edge(2, 1, -2));
        edges.add(new Edge(2, 4, 1));
        edges.add(new Edge(3, 2, -2));
        edges.add(new Edge(3, 5, -1));
        edges.add(new Edge(5, 4, 3));
        edges.add(new Edge(4, 6, 4));
        edges.add(new Edge(6, 7, 2));
        edges.add(new Edge(7, 8, 1));
        edges.add(new Edge(8, 9, 3));
        edges.add(new Edge(9, 10, -2));

        bellmanFord(edges, V, 0); // Start from node 0
    }
}
