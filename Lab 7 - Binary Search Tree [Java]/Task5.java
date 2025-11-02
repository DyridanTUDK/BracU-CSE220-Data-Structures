//Assignment Task (must Submit)
// Complete the sumOfLeaves method
public class Task5 {

    public static Integer mirrorSum( BSTNode root ){
        if (root==null) {
            return 0;
        }
        return mirrorSumHelper(root.left, root.right);
    }
    public static Integer mirrorSumHelper(BSTNode left, BSTNode right){
        if (left==null||right==null) return 0;
        Integer sum = left.elem + right.elem;
        sum+= mirrorSumHelper(left.left, right.right);
        sum+= mirrorSumHelper(left.right, right.left);
        return sum;

    }

}
