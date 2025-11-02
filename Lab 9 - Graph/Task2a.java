// Task 2a
public class Task2a {
    public int V;
    private double[][] w;
    public Task2a(int vertices){
        this.V = vertices;
        this.w = new double[vertices][vertices];
    }
    public void addEdges(int u, int v, double wt){
        if (u==v) return;
        if(u<0||v<0||u>=V||v>=V) return; 
        w[u][v] = wt;
        w[v][u] = wt;
    }
    public int argMaxWeightedDegree(){
        int bestVertex = 0;
        double bestSum = weightedDegree(0);
        for(int i = 1 ;i<V; i++){
            double sum = weightedDegree(i);
            if (sum>bestSum||(sum==bestSum&&i<bestVertex)) {
                bestSum = sum;
                bestVertex = i;
            }
        }
        return bestVertex;
    }
    public double weightedDegree(int i){
        double sum = 0.0;
        for(int j=0;j<V;j++) sum+= w[i][j];
        return sum;
    }
}
