// Task0b
import java.util.*;
public class Task0b {
    public int V;
    private List<List<Integer>> adjList;
    public Task0b(int vertices){
        this.V = vertices;
        this.adjList = new ArrayList<>(vertices);
        for(int i =0; i<vertices;i++){
            adjList.add(new ArrayList<>());
        }

    }
    public void addEdge(int u, int v){
        if(u<0||v<0||u>=V||v>=V||u==v) return;
        adjList.get(u).add(v);
    }
    public void printList(){
        System.out.println("Adjacent List:");
        for (int i = 0; i < V; i++) {
            System.out.println(i+"->");
            for(int nb: adjList.get(i)){
                System.out.print(nb+" ");
            }
            System.out.println();
        }
    }

}
