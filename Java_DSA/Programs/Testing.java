
package Programs;
import java.util.Scanner;

public class Testing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int arr[] = {2, 8, 5, 9, 10, 17, 12};
        sorting s1 = new sorting();
        s1.sorting(arr);
        s1.displaySortedData();

        int n = sc.nextInt();
        fibonacci f1 = new fibonacci();
        f1.fibonacci(n);

        int num = sc.nextInt();
        checkPrime check1 = new checkPrime();
        check1.checkPrime(num);

        ReverseString r1 = new ReverseString();
        r1.ReverseString("Hello");
        r1.display();
    }
}

class sorting {
    int arr[];
    void sorting(int arr[]) {
        this.arr = arr;
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1;j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    void displaySortedData() {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}

class fibonacci{
    int n;
    void fibonacci(int n){
        this.n = n;
        int first = 0;
        int second = 1;
        int next = 0;
        for(int i = 1; i<=n; i++){
            System.out.print(first+" ");
            next = first+second;
            first = second;
            second = next;
        }
    }
}

class checkPrime{
    int num;
    void checkPrime(int num){
        this.num = num;
        if(num == 2 | num==3) {
            System.out.println("it is a Prime Number");
        }
        for(int i = 2; i<=num/2; i++){
            if(num%i==0){
                System.out.println("Not Prime!!!");
                return;
            }
        }
        System.out.println("it is a Prime Number");
    }
}

class ReverseString {
    String str;
    String reverse = "";
    void ReverseString(String str){
        this.str = str;
        for(int i = str.length()-1; i>=0; i--){
            reverse = reverse+str.charAt(i);
        }
    }
    void display() {
        System.out.println("Original String: " + str);
        System.out.println("Reversed String: " + reverse);
    }
}



