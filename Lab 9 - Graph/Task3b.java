// Task 3b
import java.util.*;
public class Task3b {
    private static class Edge{
        int to; double wt; 
        Edge(int t, double w){
            to=t;
            wt=w;
        }
    }
    private int V;
    private List<List<Edge>> adj;
    public Task3b(int vertices){
        this.V = vertices;
        this.adj = new ArrayList<>(vertices);
        for (int i = 0; i < vertices; i++) {
            adj.add(new ArrayList<>());
        }
    }
    public void addEdges(int u, int v, double wt){
        if(u<0||v<0||u>=V||v>=V||u==v) return;
        adj.get(u).add(new Edge(v, wt));
    }
    public int outDegree(int u){
        return adj.get(u).size();
    }
    public int argMaxOutDegree(){
        int best=0;
        int bestDeg = outDegree(0);
        for (int i = 1; i < V; i++) {
            int deg = outDegree(i);
            if (deg>bestDeg||(deg==bestDeg&&i<best)) {
                best =  i; 
                bestDeg = deg;
            }
        }
        return best;
    }
    public double outWeightSums(int u ){
        double s = 0.0;
        for(Edge e:adj.get(u))s+=e.wt;
        return s;
    }
    public int argMaxOutWeightSum(){
        int best = 0;
        double bestSum = outWeightSums(0);
        for (int i = 1; i < V; i++) {
            double sum = outWeightSums(i);
            if (sum>bestSum||(sum==bestSum&&i<best)) {
                best = i; 
                bestSum = sum;
            }
        }
        return best;
    }
}
