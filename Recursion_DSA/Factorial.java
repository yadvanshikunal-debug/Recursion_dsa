package Recursion_DSA;
import java.util.Scanner;
public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number :-> ");
        int fact = sc.nextInt();
        int ans = factorial(fact);
        System.out.print("Factorial is : "+ans);
    }
    public static int factorial(int fact) {
        if(fact == 0 || fact == 1) return 1;
        return fact*factorial(fact-1);
    }
}
