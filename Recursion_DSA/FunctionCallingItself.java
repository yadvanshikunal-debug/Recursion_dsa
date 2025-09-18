package Recursion_DSA;

public class FunctionCallingItself {
    public static void main(String[] args) {
        ajay(1);
    }
    public static  void ajay(int n) {
        if(n==10) return;
        System.out.println("hello ajay");
        ajay(n+1);
    }
}
