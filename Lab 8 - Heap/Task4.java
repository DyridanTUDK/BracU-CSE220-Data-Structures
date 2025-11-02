//Task 4
public class Task4 {
    public static void main(String[] args){
        int[] num = {4,10,2,8,6,7};
        int k = 3;
        int[] topK = findTopK(num, k);

        System.out.print("Top "+k+" largest element: [");
        for(int i =0;i<topK.length;i++){
            System.out.print(topK[i]+" ");
        }
        System.out.println("]");
    }
    public static int[] findTopK(int[]nums,int k){
        MaxHeap heap = new MaxHeap(nums.length);
        for(int num:nums){
            heap.insert(num);
        }
        int[] result = new int[k];
        for (int i=0;i<k;i++){
            result[i] = heap.extractMax();
        }
        return result;
    }

}
