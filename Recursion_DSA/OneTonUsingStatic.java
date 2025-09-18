package Recursion_DSA;

import java.util.Scanner;

public class OneTonUsingStatic {
    static int n;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        n=sc.nextInt();
        print(1);
    }
    public static void print(int x) {
        if(x>n) return;
        System.out.print(x+" ");
        print(x+1);
    }
}
