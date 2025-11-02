//Assignment Task (must Submit)
// Complete the rangeSum method
public class Task4 {
    public static Integer rangeSum( BSTNode root, Integer low, Integer high ){
        if(root==null) return 0;
        if ((Integer)root.elem<low) {
            return rangeSum(root.right, low, high);
        }
        if ((Integer)root.elem>high) {
            return rangeSum(root.right, low, high);
        }
        return root.elem+rangeSum(root.left, low, high)+rangeSum(root.right, low, high); // remove this line
    }
}
