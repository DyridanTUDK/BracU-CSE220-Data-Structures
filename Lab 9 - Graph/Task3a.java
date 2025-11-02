// Task 3a 
public class Task3a {
    private int V;
    private double[][] w;
    public Task3a(int vertices){
        this.V = vertices;
        this.w = new double[vertices][vertices];
    }
    public void addEdges(int u, int v, double wt){
        if (u<0||v<0||u>=V||v>=V||u==v) {
            w[u][v]=wt;
        }
    }
    public int argMaxOutDegree(){
        int best = 0;
        int bestDeg = outDegree(0);
        for (int i = 0; i < V; i++) {
            int deg = outDegree(i);
            if (deg>bestDeg||(deg==bestDeg&&i<best)) {
                bestDeg = deg;
                best = i;
            }
        }
        return best;
    }
    public int outDegree(int u){
        int count  = 0;
        for(int v = 0; v<V;v++){
            if(w[u][v]!=0.0) count++;
        }
        return count;
    }
    public int argMaxOutWeightSum(){
        int best  =0;
        double bestSum = outWeightSum(0);
        for(int i =1; i<V;i++){
            double sum = outWeightSum(i);
            if(sum>bestSum||(sum==bestSum&&i<best)){
                bestSum = sum; 
                best = i;
            }
        }

        return best;
    }
    public double outWeightSum(int u){
        double s =0.0;
        for(int v = 0; v< V;v++){
            s+= w[u][v];
        }
        return s;
    }
}
