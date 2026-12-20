package Programs;

import java.util.Scanner;

public class FrequencyCount {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0; i<size; i++){
            arr[i] = sc.nextInt();
        }

        int[] frequency = new int[100];
        for (int num:arr){
            frequency[num]++;
        }
        for(int i = 0; i<frequency.length; i++){
            if(frequency[i]==2){
                System.out.println(i);
            }else{
                return;
            }
        }
    }
}
