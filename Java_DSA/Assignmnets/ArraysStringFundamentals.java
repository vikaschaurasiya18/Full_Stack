package Assignmnets;
import java.util.*;
public class ArraysStringFundamentals {
    public static void main(String[] args){
          Scanner sc = new Scanner(System.in);

//Q1   Array Basics--Sum and Average-----------------------

//        int size = sc.nextInt();
//        int[] numbers = new int[size];
//        for(int i = 0; i<size; i++){
//            numbers[i] = sc.nextInt();
//        }
//        int sum = 0;
//        for(int num : numbers){
//            sum+=num;
//        }
//        double average = (double) sum/size;
//        System.out.println("Sum: "+sum);
//        System.out.println("average: "+average);

//Q2    Find MAx and Min in an Array------------------------------

//        int size = sc.nextInt();
//        int[] numbers = new int[size];
//        for(int i = 0; i<size; i++){
//            numbers[i] = sc.nextInt();
//        }
//        int maximum = 0;
//        for(int num : numbers) {
//            if (maximum < num) {
//                maximum = num;
//            }
//        }
//        int minimum = maximum;
//        for(int num : numbers){
//            if(minimum>num){
//                minimum = num;
//            }
//        }
//        System.out.println("Maximum: "+maximum);
//        System.out.println("Minimum: "+minimum);

//Q3    2D Array--Matrix Addition--------------------

        //Taking input of Matrix1:

//        System.out.println("Enter matrix 1: ");
//        int[][] matrix1 = new int[2][2];
//        for(int i = 0; i<2; i++){
//            for(int j = 0; j<2; j++){
//                matrix1[i][j] = sc.nextInt();
//            }
//        }
        // Taking input of Matrix2:

//        System.out.println("Enter matrix 2: ");
//        int[][] matrix2 = new int[2][2];
//        for(int i = 0; i<2; i++){
//            for(int j = 0; j<2; j++){
//                matrix2[i][j] = sc.nextInt();
//            }
//        }
//        int sum[][] = new int[2][2];
//        for(int i = 0; i<2; i++){
//            for(int j = 0; j<2; j++){
//                sum[i][j] = matrix1[i][j]+matrix2[i][j];
//            }
//        }
//        System.out.println("Resultant Matrix: ");
//        for(int i = 0; i<2; i++){
//            for(int j = 0; j<2; j++){
//                System.out.print(+sum[i][j]+" ");
//            }
//            System.out.println();
//        }

//Q4   Reverse an Array:--------------------------------

//        int size = sc.nextInt();
//        int[] numbers = new int[size];
//        for(int i = 0; i<size; i++){
//            numbers[i] = sc.nextInt();
//        }
//        for(int i = size-1; i>=0; i--){
//            System.out.print(numbers[i]+" ");
//        }

//Q5   String Methods Exploration:---------------------------

//        String word = sc.nextLine();
//        String Substring = word.substring(0,3);
//        boolean containsA = word.contains("a");
//        System.out.println("Length "+ word.length());
//        System.out.println("Uppercase: "+ word.toUpperCase());
//        System.out.println("Uppercase: "+ word.toLowerCase());
//        System.out.println("Substring(first 3 chars): "+Substring);
//        System.out.println("Contains 'a':"+ containsA);

//Q6   String Immutability Demonstration:--------------------------

//        String first = sc.next();
//        String second = sc.next();
//        String concatenation = first+second;
//        System.out.println("Original String: "+ first);
//        System.out.println("After Concatenation: "+ concatenation);
//        System.out.println("Note: Strings are immutable — concatenation creates a
//        new String object instead of modifying the original.");

//Q7   Palindrome Check:--------------------------------------

//        String word = sc.next();
//        String newword = word.toLowerCase();
//        String reverse = "";
//        for(int  i = word.length()-1; i>=0; i--){
//            reverse = reverse+ newword.charAt(i);
//        }
//        if(newword.equals(reverse)){
//            System.out.println(word+" is a palindrome");
//        } else{
//            System.out.println(word+" is not a palindrome");
//        }

//Q8   StringBuilder vs String Performance Concept:---------------------

//        StringBuilder sent = new StringBuilder("Java ");
//        sent.append("is ");
//        sent.append("a ");
//        sent.append("great ");
//        sent.append("language");
//        System.out.println(sent);
//        sent = sent.reverse();
//        System.out.println(sent);
    }
}
