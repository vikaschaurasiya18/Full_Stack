package apnaCollege;
import java.util.Scanner;

public class Recursion {


//    static void printNum(int n){
//        if(n==0){
//            return;
//        }
//        System.out.println(n);
//        printNum(n-1);
//
//    }
//    static int sum(int n){
//        if(n == 0){
//            return 0;
//        }
//        return n + sum(n-1);
//    }
//    static int printSum(int i, int n){
//        if(i==n+1){
//            return 0;
//        }
//        return i+printSum(i+1,n);
//
//    }
//    static int factorial(int n){
//        if(n==0){
//            return 1;
//        }
//        return n*factorial(n-1);
//    }
    static void fibonacci(int a, int b, int n){
        if(n == 0){
            return;
        }
        int c = a+b;
        System.out.print(c+" ");
        fibonacci(b,c,n-1);
    }
//    static int printPower(int x, int n){
//        if(x==0){
//            return 0;
//        }
//        if(n==0){
//            return 1;
//        }
//
//        return x*(printPower(x,n-1));
//    }
//    static int calPower(int x, int n){
//        if(x==0){
//            return 0;
//        }
//        if(n==0){
//            return 1;
//        }
//        if(n%2==0){
//            return calPower(x, n/2) * calPower(x,n/2);
//        }
//        else {
//            return calPower(x, n/2) * calPower(x,n/2)*x;
//        }
//    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        printNum(5);

//        System.out.println(sum(10));

//        int sum = printSum(11,15);
//        System.out.println(sum);

//        int fact = factorial(0);
//        System.out.println(fact);

        int a = 0;
        int b = 1;
        int n = sc.nextInt();
        System.out.print(a+" ");
        System.out.print(b+" ");
        fibonacci(a,b,n-2);

//        int result = printPower(5,2);
//        System.out.println(result);
//
//        int result1 = calPower(5,2);
//        System.out.println(result1);





    }
}
