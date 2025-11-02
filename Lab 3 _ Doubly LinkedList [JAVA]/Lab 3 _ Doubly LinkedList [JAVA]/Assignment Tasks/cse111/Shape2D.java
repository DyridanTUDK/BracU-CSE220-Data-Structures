package cse111;

public class Shape2D {
    double area;
    String shape;
    Shape2D(){
        shape = "Square";
        int length = 5;
        area = length*length;
        System.out.println("A "+ shape+ " has been created with length:"+ length);
    }
    Shape2D(int a,int b){
        shape = "Rectangle";
        area = a*b;
        System.out.println("A "+ shape+ " has been created with length:"+a+ " breadth: "+b);
    }
    Shape2D(int a ,int b, String name ){
            area = 1/2*a*b;
            System.out.println("A "+ name + " has been created with height: "+ a + "and base: "+b);
    }
    Shape2D(int a , int b , int c){
        shape = "Triangle";
        double s = (a+b+c)/2;
        double rough = s*(s-a)*(s-b)*(s-c);
        area = Math.sqrt(rough);
        System.out.println("A "+ shape+ " has been created with the following sides:"+a+", "+b+", "+c);
    }

    void area(){
        System.out.println("The area of the "+shape+" is: "+ area);
    }
}
