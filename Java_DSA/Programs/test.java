package Programs;
import java.util.Scanner;
public class test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int count = 0;

        String str = String.valueOf(N);

        String rev = "";

        for(int i=str.length()-1;i>=0; i--){
            rev = rev+str.charAt(i);
        }
        int num = Integer.parseInt(rev);

        while (num > 0) {
            int x = num % 10;
            if (x%2 != 0) {
                System.out.print(x+" ");
                count++;
            }
            num = num / 10; // Updates num by removing the last digit
        }

        if(count==0){
            System.out.print(-1);
        }
    }
}
