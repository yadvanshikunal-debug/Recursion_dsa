package Recursion_DSA;

public class GCD {
//    public static int gcd(int a , int b) {
//        int hcf = 1;
//        for (int i = 2;i<Math.min(a,b);i++) {
//            if(a%i == 0 || b%i == 0) {
//                hcf = i;
//            }
//        }
//        return hcf;
        public static int gcd(int a , int b ){
            if(a==0) return b;
            return gcd(b%a,a);

    }

    public static void main(String[] args) {
        int prime = gcd(17,19);
        System.out.println(prime);
        int notprime = gcd(12,16);
        int lcm = (12*16)/notprime;
        System.out.println("Gcd of 12 and 16 are"+notprime+" and lcm is " +lcm);
    }
}
