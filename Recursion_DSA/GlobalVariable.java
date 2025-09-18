package Recursion_DSA;

public class GlobalVariable {
    static int x = 10;
    public static void main(String[] args) {
        System.out.println(x);
        int x = 19; //check color
        fun();
        System.out.println(x);
    }
    public static void fun(){
        x = 20; //any method change static value
    }

}
