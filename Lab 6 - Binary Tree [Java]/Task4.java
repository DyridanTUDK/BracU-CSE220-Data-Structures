
public class Task4 {

    public static void swapChild( BTNode root, int lvl, int M ){
        if(root==null||lvl>=M) return;
        BTNode tmp =  root.left;
        root.left =  root.right;
        root.right =  tmp;

        swapChild(root.left, lvl+1, M);
        swapChild(root.right, lvl+1, M);
    }

}