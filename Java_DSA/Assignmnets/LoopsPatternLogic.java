package Assignmnets;
import java.util.*;

public class LoopsPatternLogic {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

//Q1   Print Numbers 1 to N(for loop):------------------------------
//        int n = sc.nextInt();
//        for(int i = 1; i<=n; i++){
//            System.out.println(i);
//        }

//Q2   Sum of Digits(while loop):-------------------------------

//        int num = sc.nextInt();
//        int sum = 0;
//        while(num>0){
//            int digit = num % 10;
//            sum = sum+digit;
//            num = num / 10;
//        }
//        System.out.println("Sum of digits = "+ sum);

//Q3    Menu-Driven Program(do-while loop):----------------------------

//        int choice;
//        System.out.println("--- MENU ---");
//        System.out.println("1. Print Square of a number");
//        System.out.println("2. Print Cube of a number");
//        System.out.println("3. Exit");
//        do {
//            System.out.print("Enter your choice: ");
//            choice = sc.nextInt();
//            if (choice == 1) {
//                System.out.print("Enter a number: ");
//                int num = sc.nextInt();
//                System.out.println("Square: " + (num * num));
//                 } else if (choice == 2) {
//                System.out.print("Enter a number: ");
//                int num = sc.nextInt();
//                System.out.println("Cube: " + (num * num * num));
//            } else if (choice == 3) {
//                System.out.println("Exiting Program...");
//            } else {
//                System.out.println("Invalid choice!");
//            }
//        }
//        while (choice != 3);

//Q4   Skip Multiples (Continue) & Stop at Limit(break)----------------------------

//        for(int i = 1; i<=20; i++){
//            if(i%3==0){
//                continue;
//            }else if(i>18){
//                break;
//            }
//            System.out.println(i);
//        }

//Q5     Multiplication Table (Nested Loops);

//        int num = sc.nextInt();
//        for(int i = 1; i<=10; i++){
//            System.out.println(num+" x "+i+" = "+num*i);
//        }
//        System.out.println();
//
//        for(int i = 1; i<=num; i++){
//            System.out.println("Table of "+ i);
//            for(int j = 1; j<=10; j++){
//                System.out.println(i+" x "+j+" = "+i*j);
//            }
//            System.out.println();
//        }

//Q6    Star Pattern (Right Triangle)----------------------------

//        int n = sc.nextInt();
//        for(int i =1; i<=n; i++){
//            for(int j = 1; j<=i; j++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

//Q7   Number Pyramid Pattern:-------------------------------------

//        int n = sc.nextInt();
//        for(int i =1; i<=n; i++){
//            for(int j = 1; j<=i; j++){
//                System.out.print(j+" ");
//            }
//            System.out.println();
//        }

//Q8   Prime Numbers in a Range (Iterations Problem Solving)------------------------------------

//        System.out.print("Enter Start Number: ");
//        int start = sc.nextInt();
//        System.out.print("Enter End Number: ");
//        int end = sc.nextInt();
//        for(int i =start; i<=end; i++){
//            boolean isPrime = true;
//            for(int j = 2; j<i/2; j++){
//                if(i%j==0){
//                    isPrime = false;
//                    break;
//                }
//            }
//            if(isPrime){
//                System.out.print(i+" ");
//            }
//        }
    }
}
