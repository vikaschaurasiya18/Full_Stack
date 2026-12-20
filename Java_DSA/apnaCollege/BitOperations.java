package apnaCollege;
import java.util.*;
public class BitOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

//      ******* GET BIT ********

//        int n = 5;
//        int pos = 2;
//        int bitMask = 1<<pos;
//        if((n & bitMask) ==0){
//            System.out.println(0);
//        }else{
//            System.out.println(1);
//        }

//      ******** SET BIT ********

        int n = 5;
        int pos = 1;
        int bitMask = 1<<pos;
        int newNumber = n | bitMask;
        System.out.println(newNumber);
    }
}
