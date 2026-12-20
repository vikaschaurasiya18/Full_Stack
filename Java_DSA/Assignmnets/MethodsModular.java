package Assignmnets;
import java.util.*;
public class MethodsModular {

//Q1   Basic Method--Check Even or Odd:----------------------
//    public static String checkEvenOdd(int num){
//        if(num%2==0){
//            return "Even";
//        } else{
//            return "Odd";
//        }
//    }

//Q2    Method with Parameters & Return type--Area calculator:------------------
//    public static double calculateArea(double length, double width){
//        return length*width;
//    }

//Q3  Method Overloading--Add Numbers:---------------------
//     public static int add(int a, int b){
//         return a+b;
//     }
//     public static double add(double a, double b){
//         return a+b;
//     }
//     public static int add(int a, int b, int c){
//         return a+b+c;
//     }

//Q4   Variable Scope Demonstration:--------------------------
//        public static class ScopeDemo{
//        int count = 10;
//        public void variable(){
//            int count = 20;
//            System.out.println(count);
//            System.out.println(this.count);
//        }
//    }

//Q5    Recursive Programs.Factorial:-----------------------------------

//     static int factorial(int n) {
//      if (n == 0 || n == 1) {
//        return 1;
//      }
//     return n * factorial(n - 1);
//      }

//Q6    Recursive Fibonacci Series:----------------------------------
     static int fibonacci(int n){
         if (n == 0) {
             return 0;
         }
         if (n == 1) {
             return 1;
         }
         return fibonacci(n - 1) + fibonacci(n - 2);
     }


//-------------------------------------------------------------------------------------------------------------------

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        //Q1:-----------
//        int num = sc.nextInt();
//        String result = checkEvenOdd(num);
//        System.out.println(+num+" is "+result);

        //Q2:---------------
//        double length = sc.nextDouble();
//        double width = sc.nextDouble();
//        double area = calculateArea(length,width);
//        System.out.println("Area of rectangle: "+area);

        //Q3:----------------------
//        int add1 = add(sc.nextInt(), sc.nextInt());
//        double add2 = add(sc.nextDouble(), sc.nextDouble());
//        int add3 = add(sc.nextInt(), sc.nextInt(), sc.nextInt());
//        System.out.println("add(int,int) = "+add1);
//        System.out.println("add(double,double) = "+add2);
//        System.out.println("add(int,int,int) = "+add3);

        //Q4:-------------------------------
//        ScopeDemo obj = new ScopeDemo();
//        obj.variable();

        //Q5:----------------------------------
//        int n = sc.nextInt();
//        System.out.println("Programs.Factorial of " + n + " = " + factorial(n));


        //Q6:--------------------------------
        int N = sc.nextInt();
        System.out.print("Fibonacci series: ");
        for (int i = 0; i < N; i++) {
            System.out.print(fibonacci(i) + " ");
        }
     }
}
