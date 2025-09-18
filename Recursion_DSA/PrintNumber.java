package Recursion_DSA;

public class PrintNumber {
    public static void main(String[] args) {
        System.out.println("Increasing order");
        printIncreasingOrder(5);
        System.out.println("Decreasing order");
        printDecreasingOrder(5);
    }
    public static void printIncreasingOrder(int n) {
        if (n==0) return;
        printIncreasingOrder(n-1);
        System.out.println(n);

    }
    public static void printDecreasingOrder(int n) {
        if(n==0) return;
        System.out.println(n);
        printDecreasingOrder(n-1);
    }
}
