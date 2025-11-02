// Tester Code for Task 0 and 1 
public class UnweightedGraphTester {
    public static void main(String[] args) {
        int[][] edges = {
            {0,1},{0,2},{0,3},{0,4},{0,5},
            {1,2},{1,3},{1,5},
            {2,3},{2,4},{2,6},
            {3,4},{3,5},
            {4,5},{4,6},
            {5,6}
        };
        Task0b g0b = new Task0b(7);
        Task0a g0a = new Task0a(7);
        Task1a g1a = new Task1a(7);
        Task1b g1b = new Task1b(7);
        for(int[]e: edges){
            g0a.addEdge(e[0], e[1]);
            g0b.addEdge(e[0], e[1]);
            g1a.addEdge(e[0], e[1]);
            g1b.addEdge(e[0], e[1]);
        }
        System.out.println("Tester for 0a:");
        g0a.printMatrix();
        System.out.println("Tester for 0b:");
        g0b.printList();
        System.out.println("Tester for 1a:");
        g1a.printMatrix();
        System.out.println("Tester for 1b:");
        g1b.printList();
    }
}   
