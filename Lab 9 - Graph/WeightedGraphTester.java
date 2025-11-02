// Tester code for Task 2,3,5
public class WeightedGraphTester {
    public static void main(String args[]){
        int[][] E = {
        {0,1},{0,2},{0,3},{0,4},{0,5},
        {1,2},{1,3},{1,5},
        {2,3},{2,4},{2,6},
        {3,4},{3,5},
        {4,5},{4,6},
        {5,6}
    };

        double[] W = {2.5,1.0,3.2,0.8,4.0, 1.7,2.1,0.5, 2.9,1.3,1.1, 3.6,0.7, 2.0,1.2, 2.4};
        Task2a g2a = new Task2a(7);
        Task2b g2b = new Task2b(7);
        Task3a g3a = new Task3a(7);
        Task3b g3b = new Task3b(7);
        Task4a g4a = new Task4a(7);
        Task4b g4b = new Task4b(7);
        for(int i=0;i<E.length;i++){
            g2a.addEdges(E[i][0],E[i][1],W[i]);
            g2b.addEdge(E[i][0], E[i][1], W[i]);
            g3a.addEdges(E[i][0], E[i][1], W[i]);
            g3b.addEdges(E[i][0], E[i][1], W[i]);
            g4a.addEdges(E[i][0], E[i][1], W[i]);
            g4b.addEdges(E[i][0], E[i][1], W[i]);
        }
        System.out.println("Task2a: The best vertex with maximum weight is Vertex: " + g2a.argMaxWeightedDegree());
        System.out.println("Task2b: The best vertex with maximum weight is Vertex: " + g2b.argMaxWeightedDegree());
        
        System.out.println("Task3a: The best vertex with maximum out-degree Vertex is : " + g3a.argMaxOutDegree());
        System.out.println("Task3a: The best vertex with maximum out-wight Sum Vertex is : " + g3a.argMaxOutWeightSum());
        System.out.println("Task3b: The best vertex with maximum out-degree Vertex is : " + g3b.argMaxOutDegree());
        System.out.println("Task3b: The best vertex with maximum out-wight Sum Vertex is : " + g3b.argMaxOutWeightSum());

        System.out.println("Task4a: Before (Directed):");
        g4a.printMatrix();
        
        g4a.makeUndirected();
        System.out.println("Task4a: After (Undirected):");
        g4a.printMatrix();
        
        System.out.println("Task4b: Before (Directed):");
        g4b.printList();
        
        g4b.makeUndirected();
        System.out.println("Task4b After (Undirected):");
        g4b.printList();

        
    };
}