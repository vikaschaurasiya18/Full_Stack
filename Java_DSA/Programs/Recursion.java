package Programs;

import java.util.Scanner;

public class Recursion {
    public static void show(int num){
        if(num == 0){
            return;
        }
        System.out.println(num);
        show(num - 1);
        System.out.println(num);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        show(5);
    }
}