//Assignment Task 01: Container with Most Water
class AssgnTask1{

    //Complete this method so that it gives the Expected Output
    //YOU ONLY HAVE TO SUBMIT THIS METHOD, NO OTHER DRIVER CODE
    public static void mostWater( Integer[] height ){

        //TO DO
        int left_most_height= 0;
        int right_most_height= height.length-1;
        int max_area = 0;
        
        while (left_most_height<right_most_height) {
            // with 2 pointers, check the left and right heights and set and variable with that, and check for their difference and make area combitionation. 
            int current_height;
            if (height[left_most_height] < height[right_most_height]) {
                current_height=height[left_most_height];
            }
            else{
                current_height =height[right_most_height];
            }
            // area calculation.
            int index_difference = right_most_height-left_most_height;
            int temp_area = current_height*index_difference;
            // check and update max_area
            if(temp_area>max_area){
                max_area = temp_area; 
            }
            // moving the pointer, by comaparing the left and right height.
            if (height[left_most_height]<height[right_most_height]) {
                left_most_height++;
            }
            else{
                right_most_height--;
            }

        }
        System.out.println(max_area);

    }

    //DO NOT CHANGE ANY DRIVER CODE BELOW THIS LINE
    public static void main(String[] args){
        Integer[] array = {1,8,6,2,5,4,8,3,7};
        System.out.println("Given Array: ");
        System.out.println("\nExpected Output:");
        System.out.print("49");
	System.out.print("\nYour Output:\n");
        mostWater( array );

    }
}
