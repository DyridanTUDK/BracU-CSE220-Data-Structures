//Assignment Task (must Submit)
// Complete the isBST method
public class Task6 {
    public static Boolean isBST( BSTNode root ){
        return check(root, Integer.MIN_VALUE, Integer.MAX_VALUE); 
    }
    public static boolean check(BSTNode node, int min, int max){
        if(node == null) return true;
        if ((Integer)node.elem<=min||node.elem>=max) {
            return false;
        }
        return check(node.left, min, (Integer)node.elem)&& check(node.right, (Integer)node.elem, max);
    }
}
