//Assignment Task 04: Game Arena
class AssgnTask4{

    //Complete this method so that it gives the Expected Output
    //YOU ONLY HAVE TO SUBMIT THIS METHOD, NO OTHER DRIVER CODE
    public static void playGame( Integer[][] arena ){
        
        //For this task you don't need to create any new 2D array
        //just print the result inside the function
        
        //TO DO


        // first I need check for a player block, which means I have to go throught every and coloum, then check the adjects blocks for 2s and totals the points
        int rows = arena.length;
        int cols = arena[0].length;
        int t_points = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int current_val = arena[i][j];
                if(current_val%50==0&&current_val!=0){
                //   played block identified and current point variable to store the values 
                    int points = 0;
                    // check for up,down,left&right block
                    if(i>0&&arena[i-1][j]==2){
                        points+=2;
                    }
                    if(i<rows-1&&arena[i+1][j]==2){
                        points+=2;
                    }
                    if(j>0&&arena[i][j-1]==2){
                        points+=2;
                    }
                    if(j<cols-1&&arena[i][j+1]==2){
                        points+=2;
                    }
                    t_points+=points;
                }
            }
        }
        
        System.out.println("Points Gained: "+t_points);
        if(t_points>=10){
            System.out.println("Your team has survived the game.");
        }else{
            System.out.println("Your team is out");
        }

    }

    //DO NOT CHANGE ANY DRIVER CODE BELOW THIS LINE
    public static void main(String[] args){
        Integer[][] arena = {
            {0,2,2,0},
            {50,1,2,0},
            {2,2,2,0},
            {1,100,2,0}
        };
        System.out.println("Given Arena: ");
        Arr.print2D(arena);
        
        System.out.println("\nExpected Output:");
        System.out.print("Points Gained: 6. Your team is out.\n");
        
        System.out.print("\nYour Output:\n");
        playGame( arena );

        System.out.print("\n======================\n");

        Integer[][] arena1 = {
            {0,2,2,0,2},
            {1,50,2,1,100},
            {2,2,2,0,2},
            {0,200,2,0,0}
        };
        System.out.println("\nGiven Arena: ");
        Arr.print2D(arena1);
        
        System.out.println("\nExpected Output:");
        System.out.print("Points Gained: 14. Your team has survived the game.\n");
        
        System.out.print("\nYour Output:\n");
        playGame( arena1 );
    }
}