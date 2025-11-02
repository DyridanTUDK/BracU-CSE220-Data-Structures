// Task 4b
import java.util.*;
public class Task4b {
    public static class Edge{
        int to; double wt;
        Edge(int t, double w){
            to = t;
            wt = w;
        }
    }
    private int V;
    private final List<List<Edge>> adj;
    public Task4b(int ver){
        this.V = ver;
        this.adj =  new ArrayList<>(ver);
        for (int i = 0; i < ver; i++) {
            adj.add(new ArrayList<>());
        }

    }
    public void addEdges(int u, int v, double wt){
        if(u<0||v<0||u>=V||v>=V||u==v) return;
        adj.get(u).add(new Edge(v, wt));
    }

    public void makeUndirected(){
        for (int u = 0; u < V; u++) {
            for(Edge e: new ArrayList<>(adj.get(u))){
                int v = e.to;
                double wt = e.wt;
                boolean found = false;
                for(Edge rev: adj.get(v)){
                    if(rev.to == u&&rev.wt ==wt){
                        found = true;
                        break;
                    }
                }
                if(!found){
                    adj.get(v).add(new Edge(u, wt));
                }
            }
        }
    }

    public void printList(){
        System.out.println("Adjacency List:");
        for(int i=0;i<V;i++){
            System.out.println(i+"->");
            for(Edge e: adj.get(i)){
                System.out.println("("+e.to+","+e.wt+")");
            }
            System.out.println();
        }
    }
}
