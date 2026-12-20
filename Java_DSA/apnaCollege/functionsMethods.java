package apnaCollege;

import java.util.Scanner;

public class functionsMethods {

    //F1
//    public static void printMyName(String name){
//        System.out.println("Hi.."+name);
//    }

    //F2
//    public static int sum(int a, int b) {
//    return a + b;
//    }

    //F3
//    public static int factorial(int n) {
//        int fact = 1;
//        for (int i = n; i >= 1; i--) {
//            fact *= i;
//        }
//        return fact;
//    }

    //F4
//    public static double calculateAverage(int a, int b, int c){
//        return (double) (a+b+c)/3;
//    }

    //F5
//    public static int sumOdd(int n){
//        int sum = 0;
//        for (int i = 1; i <= n; i++) {
//            if (i%2!=0){
//                sum+=i;
//            }
//        }
//        return sum;
//    }

    //F6
//    public static int findGreatest(int a, int b) {
//        if (a > b) {
//            return a;
//        } else if (b > a) {
//            return b;
//        } else {
//            return a;
//        }
//    }

    //F7
//    public static double circumference(int radius){
//        return (double) 2*3.14*radius;
//    }

    //F8
//    public static int eligibleVoter(int age){
//        if(age>18){
//            return 1;
//        }else {
//            return 0;
//        }
//    }

    //F9
//    public static void infiniteloop(){
//        do{
//            System.out.println("*");
//        }
//        while(true);
//    }

    //F10
//    public static int countPositive(int num) {
//        if(num>0){
//            return 1;
//        }
//        return 0;
//    }
//    public static int countNegative(int num) {
//        if(num<0){
//            return 1;
//        }
//        return 0;
//    }
//    public static int countZero(int num) {
//        if(num==0){
//            return 1;
//        }
//        return 0;
//    }

    //F11
//    public static double findPower(int x, int n){
//        return Math.pow(x,n);
//    }

    //F12
//    public static int greatestCommonDivisor(int a, int b) {
//        if (b == 0) {
//            return a;
//        }
//        return greatestCommonDivisor(b, a % b);
//    }

    //F13
//    public static void fibonacci(int n){
//        int num1 = 0;
//        int num2 = 1;
//        for(int i = 1; i <= n; i++){
//            System.out.print(num1 + " ");
//            int nextTerm = num1 + num2;
//            num1 = num2;
//            num2 = nextTerm;
//        }
//    }

    //F14
//    public static boolean hasPassed(int marks){
//        return marks > 40;
//    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //F1
//        String name = sc.nextLine();
//        printMyName(name);

        //F2
//        int a = sc.nextInt();
//        int b = sc.nextInt();
//        System.out.println(sum(a, b));

        //F3
//        int n = sc.nextInt();
//        System.out.println("The factorial of "+n+": "+ factorial(n));

        //F4
//        int a = sc.nextInt();
//        int b = sc.nextInt();
//        int c = sc.nextInt();
//        double average = calculateAverage(a, b, c);
//        System.out.println("The average of: "+a+","+b+","+c+": "+average);

        //F5
//        int n = sc.nextInt();
//        System.out.println("The sum of Odd number till n: "+sumOdd(n));

        //F6
//        int a = sc.nextInt();
//        int b = sc.nextInt();
//        int greatest = findGreatest(a, b);
//        System.out.println(greatest);

        //F7
//        int radius = sc.nextInt();
//        System.out.println("The Circumference of the circle is: "+circumference(radius));

        //F8
//        int age =  sc.nextInt();
//        if(eligibleVoter(age)==1){
//            System.out.println("Yes Eligible!!!");
//        }else {
//            System.out.println("Not Eligible!!!");
//        }

        //F9
//        infiniteloop();

        //F10
//        int positive = 0;
//        int negative = 0;
//        int zero = 0;
//        System.out.print("How many numbers do you want to enter? ");
//        int n = sc.nextInt();
//        for(int i=1;i<=n;i++) {
//            int num = sc.nextInt();
//            positive += countPositive(num);
//            negative += countNegative(num);
//            zero += countZero(num);
//        }
//        System.out.println("\nPositive numbers are " + positive);
//        System.out.println("Negative numbers are " + negative);
//        System.out.println("Zero numbers are " + zero);

        //F11
//        int x = sc.nextInt();
//        int n = sc.nextInt();
//        System.out.println("The x^n = "+findPower(x,n));

        //F12
//        System.out.print("Enter the first number: ");
//        int a = sc.nextInt();
//        System.out.print("Enter the second number: ");
//        int b = sc.nextInt();
//        int gcd = greatestCommonDivisor(a,b);
//        System.out.println("The Greatest Common Divisor (GCD) is: " + gcd);

        //F13
//        int n = sc.nextInt();
//        fibonacci(n)

        //F14
//        boolean result = hasPassed(sc.nextInt());
//        if(result){
//            System.out.println("Passed");
//        }else{
//            System.out.println("Failed");
//        }
    }
}
