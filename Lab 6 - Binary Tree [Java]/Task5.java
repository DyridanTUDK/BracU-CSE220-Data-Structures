// Complete the subtractSummation method
//ASSIGNMENT TASK MUST SUBMIT
public class Task5 {

    //===================================TASK#5===================================
    // This method takes only 1 parameter which is root of the given tree
    // This method returns an Integer
    // At times you may need to typeCast root.elem to Integer
    // You can use extra helper private static methods with extra extra params as per need
    public static Integer subtractSummation( BTNode root ){
        return left(root.left) - left(root.right); 
    }
    //============================================================================
    public static Integer left(BTNode root){
        if(root==null) return 0;
        Integer sum  = (Integer) root.elem;
        return sum + left(root.left) + left(root.right);
    }
}
