package javaProject;

public class project5 {
    public static void main(String[] args) {
        int a= 10;
        int b=25;
        System.out.println("before swap");
        System.out.println("a= " +a);
        System.out.println("b = "+b);
        //swap using a temporary variable
        int temp=a;
        a=b;
        b=temp;
        System.out.println("after swap");
        System.out.println("a = " +a);
        System.out.println("b = " +b);
    }
}
