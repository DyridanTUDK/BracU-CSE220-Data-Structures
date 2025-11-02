// Complete the levelSum method
//ASSIGNMENT TASK MUST SUBMIT
public class Task6 {

    //===================================TASK#6===================================
    // This method takes only 1 parameter which is root of the given tree
    // This method returns an Integer
    // At times you may need to typeCast root.elem to Integer
    // You can use extra helper private static methods with extra extra params as per need
    public static Integer levelSum( BTNode root ){
        //TO DO
        return travAdd(root, 1);
    }
    //============================================================================
    private static Integer travAdd(BTNode node , int lvl){
        if(node==null) return 0;
        int nodeval = (Integer) node.elem;
        int currsum;
        if (lvl%2!=0) {
            currsum = -nodeval;
        }
        else{
            currsum = + nodeval;
        }

        return currsum+travAdd(node.left, lvl+1)+travAdd(node.right, lvl+1);
    }
}
