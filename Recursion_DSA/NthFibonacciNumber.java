package Recursion_DSA;

public class NthFibonacciNumber {
    public static int fibno(int n) {
        if(n == 0 || n == 1) return n;
        return fibno(n-1) + fibno(n-2);
    }
    public static void main(String[] args) {
        int ans = fibno(10);
        System.out.println("Nth fibonacci number where n is 10 : "+ans);
    }
}
