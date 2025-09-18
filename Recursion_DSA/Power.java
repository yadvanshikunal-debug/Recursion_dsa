package Recursion_DSA;
import java.util.Scanner;
public class Power {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base value : ");
        int base = sc.nextInt();
        System.out.print("Enter power value : ");
        int pow = sc.nextInt();
        int ans = power(base,pow);
        System.out.print("Answer is : "+ans); //can use Math.pow(a,b);
    }
//    public static int power(int base , int pow) {   normal method
//        if(pow == 0) return 1;
//        return base*power(base,pow-1);
//    }
        public static int power(int base , int pow) {   //mentos method
        if(pow == 0) return 1;
        int call =  power(base,pow/2);
        if(pow%2 == 0) return call*call;
        else return call*call*base;
        }
}
