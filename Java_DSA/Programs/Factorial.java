package Programs;

import java.util.Scanner;

public class Factorial {
    public static void main(){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long factorial = 1;
        for(int i =n; i>=1; i--){
            factorial = factorial*i;
        }
        System.out.println("Factirial of "+n+" is "+factorial);
    }
}
