//Task 1 
public class MinHeap{
    private int[] heap;
    private int size;
    private int capacity;

    public MinHeap(int capacity){
        this.capacity = capacity;
        this.heap = new int[capacity];
        this.size = 0;
    }

    public void insert(int val) {
        if(size>= capacity){
           System.out.println("Heap is full!");
        }
        heap[size] = val;
        swim(size);
        size++;
    }
    private void swim(int index){
        int parent = (index-1)/2;
        while(index>0&&heap[index]<heap[parent]){
            swap(index,parent);
            index = parent;
            parent = (index-1)/2;
        }
    }
    private void swap(int i , int j){
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }
    private void sink(int index){
        int smallest = index;
        int left = 2*index+1;
        int right = 2*index+2;
        if(left<size && heap[left]<heap[smallest]){
            smallest = left;
        }
        if(right <size && heap[right]<heap[smallest]){
            smallest = right;
        }
        if(smallest!=index){
            swap(index, smallest);
            sink(smallest);
        }
    }
    public int[] sort(){
        int[] sorted =  new int[size];
        int originalSize = size;
        for(int i =0;i<sorted.length;i++){
            sorted[i] = extractMin();
        }
        size = originalSize;
        return sorted;
    }
    public void printHeap(){
        for(int i=0;i<size;i++){
            System.out.print(heap[i]+" ");
        }
    }
    public int extractMin(){
        if(size==0){
            System.out.println("Heap is empty");
        }
        int min = heap[0];
        heap[0] = heap[size-1];
        size--;
        sink(0);
        return min;
    }
    
    public int[] getHeapArr(){
        int[] arr =new int[size];
        for(int i=0;i<size;i++){
        arr[i] = heap[i];
        }
        return arr;
    }
}
