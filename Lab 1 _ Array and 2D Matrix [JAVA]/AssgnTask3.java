//Assignment Task 03: Matrix Compression
class AssgnTask3{

    //Complete this method so that it gives the Expected Output
    //YOU ONLY HAVE TO SUBMIT THIS METHOD, NO OTHER DRIVER CODE
    public static Integer[][] compressMatrix( Integer[][] matrix ){

        //For this task you'll need to create new 2D array

        //TO DO
        int rows = matrix.length;
        int cols = matrix[0].length;

        int new_row = rows/2;
        int new_cols = cols/2;

        Integer[][] new_arr = new Integer[new_row][new_cols];
        // go to index 0, then jump to 2 
        for(int i=0; i< rows; i+=2){
            for (int j = 0; j < cols; j+=2) {
                // start from 0 collect near by elements then jump to 3 element of col. 
                int top_left = matrix[i][j];
                int top_right = matrix[i][j+1];
                int bottom_left = matrix[i+1][j];
                int bottom_right = matrix[i+1][j+1];
                int sum = top_left+top_right+bottom_left+bottom_right;

                
                new_arr[i/2][j/2] = sum;
            }
        }
        //remove the line below and return the newly created Compressed 2D matrix
        return new_arr;
    }

    //DO NOT CHANGE ANY DRIVER CODE BELOW THIS LINE
    public static void main(String[] args){
        Integer[][] matrix = {
            { 1 , 2 , 3 , 4 },
            { 5 , 6 , 7 , 8 },
            { 1 , 3 , 5 , 2 },
            {-2 , 0 , 6 ,-3 }
        };
        System.out.println("Given Matrix: ");
        Arr.print2D(matrix);
        
        System.out.println("\nExpected Output:");
        System.out.print("| 14 | 22 |\n| 2  | 10 |\n");
        
        System.out.print("\nYour Output:\n");
        Integer[][] returnedArray = compressMatrix( matrix );
        Arr.print2D( returnedArray );
    }
}