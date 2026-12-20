package Programs;

import java.util.Scanner;

public class Checking {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine();
        for(int i = 2; i<n/2; i++){
            if(n%i==0){
                System.out.println("Not prime");
                return;
            }
        }

        System.out.println("the number was "+n);

        String name = sc.nextLine();
        System.out.println("Hi, "+name);
    }
}
