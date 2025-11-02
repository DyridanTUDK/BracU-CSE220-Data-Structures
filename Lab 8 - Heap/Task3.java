//Task 3
public class Task3 {
    public static void main(String[] args) {
        int[] tasks = {2,4,7,1,6};
        int m = 4;
        MinHeap heap = new MinHeap(4);
        for(int i=0;i<m;i++){
            heap.insert(0);
        }
        for(int task : tasks){
            int load = heap.extractMin();
            heap.insert(load+task);

        }
        System.out.print("Final Loads: [ ");
        heap.printHeap();
        System.out.print("]");
        
    }
}
