// Task 2b
import java.util.*;
public class Task2b {
    public static class Edge{
        int to; double wt;
        Edge(int t, double w){
            to = t;
            wt = w;
        }
    }
    private int V;
    private List<List<Edge>> adj; 
    public Task2b(int vertices){
        this.V = vertices;
        this.adj = new ArrayList<>(vertices);
        for(int i =0; i<vertices;i++){
            adj.add(new ArrayList<>());
        }
    }
    public void addEdge(int u, int v , double wt){
        if (u==v||u<0||v<0||u>=V||v>=V) {
            return; 
        }
        adj.get(u).add(new Edge(v, wt));
        adj.get(v).add(new Edge(u, wt));
    }
    public int argMaxWeightedDegree(){
        int bestVertex = 0;
        double bestSum = weightedDegree(0);
        for (int i = 0; i < V; i++) {
            double sum = weightedDegree(i);
            if (sum>bestSum||(sum==bestSum&&i<bestVertex)) {
                bestSum = sum;
                bestVertex = i;
            }
        }
        return bestVertex;
    }
    public double weightedDegree(int i ){
        double sum = 0.0;
        for(Edge e: adj.get(i)){
            sum += e.wt;
        }
        return sum;
    }
}
