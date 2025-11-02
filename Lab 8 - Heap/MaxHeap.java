//Task 2
public class MaxHeap {
    private int[] heap;
    private int size, capacity;
    public MaxHeap(int capacity){
        this.capacity = capacity;
        this.heap = new int[capacity];
        this.size = 0; 
    }
    public void insert(int val){
        if(size>= capacity){
            System.out.println("Heap is full");
        }
        heap[size] = val;
        swim(size);
        size++;
    }
    private void swim(int index){
        int parent = (index-1)/2;
        while(index>0&&heap[index]>heap[parent]){
            swap(index,parent);
            index = parent;
            parent = (index-1)/2;
        }
    }
    public int extractMax(){
        if(size==0){
            System.out.println("Heap is empty!");
        }
        int max = heap[0];
        heap[0] = heap[size-1];
        size--;
        sink(0);
        return max;
    }
    public void sink(int index){
        int largest =  index;
        int left =  2*index+1;
        int right =  2*index+2;
        if(left<size&&heap[left]>heap[largest]){
            largest = left;
        }
        if(right<size&&heap[right]>heap[largest]){
            largest = right;
        }
        if(largest!=index){
            swap(index,largest);
            sink(largest);
        }
    }
    private void swap(int i, int j){
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }
    private int[] sort(){
        int[] sorted =  new int[size];
        int originalSize = size;
        for(int i=0;i<sorted.length;i++){
            sorted[i] = extractMax();
        }
        size = originalSize;
        return sorted;
    }
    public void printHeap(){
        for (int i = 0; i < size; i++) {
            System.out.print(heap[i]+" ");
        }
        System.out.println();
    }
}
