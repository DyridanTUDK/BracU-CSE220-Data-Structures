// Task 4a
public class Task4a {
    private int V;
    private double[][] w;
    public Task4a(int vertices){
        this.V = vertices;
        this.w = new double[vertices][vertices];
    }
    public void addEdges(int u,int v, double wt ){
        if (u<0||v<0||u>=V||v>=V||u==v) return;
        w[u][v] = wt;
    }
    public void makeUndirected(){
        for (int i = 0; i < V; i++) {
            for(int j = 0; j<V;j++){
                if (w[i][j] != 0.0) {
                    w[j][i] = w[i][j];
                }
            }
        }
    }
    public void printMatrix(){
        System.out.println();
        for (int i = 0; i < w.length; i++) {
            for (int j = 0; j < w.length; j++) {
                System.out.print(w[i][j]+ " ");
            }
            System.out.println();
        }
    }
}