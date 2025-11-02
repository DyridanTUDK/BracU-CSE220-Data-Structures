//Task0a
public class Task0a {
        public int V;
        private int[][] matrix;

        public Task0a(int vertices){
            this.V = vertices;
            this.matrix = new int[vertices][vertices];
        }
        public void addEdge(int u, int v){
            if(u<0||v<0||u>=V||v>=V||u==v) return;
            matrix[u][v] = 1;
        } 
        public void printMatrix(){
            System.out.println("Adjacency Matrix");
            for(int i = 0; i<V;i++){
                for(int j =0; j<V; j++){
                    System.out.print(matrix[i][j]+" ");
                }
                System.out.println();
            }
        }
}
