package apnaCollege;

public class printPattern {
    public static void main(String[] args) {
       //  SOLID RECTANGLE:
        for(int i = 1; i<=4; i++){
            for(int j = 1; j<=5; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
       //  HOLLOW RECTANGLE:
        for(int i = 1; i<=4; i++){
            for(int j = 1; j<=5; j++){
                if(i==1 || j==1 || i==4 || j==5){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
      //   HALF PYRAMID:
        for(int i = 1; i < 5; i++){
            for(int j = 1; j <= i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
       //  INVERTED HALF PYRAMID:
        for(int i = 4; i>=1; i--){
            for(int j = 1; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
      //   INVERTED HALF PYRAMID (ROTATED BY 180 DEG):
       for(int i = 1; i<=4; i++){
           for(int j = 1; j<=4-i; j++){
               System.out.print("  ");
           }
           for(int j = 1; j<=i; j++){
               System.out.print("* ");
           }
           System.out.println();
       }
     //    HALF PYRAMID WITH NUMBERS:
        for(int i = 1; i<=5; i++){
            for(int j = 1; j<=i; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
     //    INVERTED HALF PYRAMID WIHT NUMBERS:
        for(int i = 5; i>=1; i--){
            for(int j = 1; j<=i; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
     //    FLOYD'S TRIANGLE:
        int num = 1;
        for(int i =1; i<=6; i++){
            for(int j = 1; j<=i; j++) {
                System.out.print(num+" ");
                num++;
            }
            System.out.println();
        }
     //    0-1 TRIANGLE:
        for(int i = 1; i<=5; i++){
            for(int j = 1; j<=i; j++){
                if((i+j)%2==0){
                    System.out.print(1+" ");
                }else {
                    System.out.print(0+" ");
                }
            }
            System.out.println();
        }
     //    SOLID RHOMBUS:
        for(int i = 1; i<=5; i++){
            for(int j = 1; j<=5-i; j++){
                System.out.print("  ");
            }
            for(int j = 1; j<=5; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
     //    NUMBER PYRAMID:
        for(int i = 1; i<=5; i++){
            for(int j = 1; j<=5-i; j++){
                System.out.print(" ");
            }
            for(int j = 1; j<=i; j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }
     //    PALINDROMIC NUMBER PYRAMID:
        for(int i = 1; i<=5; i++){
            for(int j = 1; j<=5-i; j++){
                System.out.print("  ");
            }
            for(int j = i; j>=1; j--){
                System.out.print(j+" ");
            }
            for(int j = 2; j<=i; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
     //    BUTTERFLY PATTERN:
        int n =4;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            for (int k = 1; k <= 2*(n-i); k++) {
                System.out.print("  ");
            }
            for(int k =1; k<=i; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        // lower
        for(int i = n;i>=1; i--){
            for(int j = 1; j<=i; j++){
                System.out.print("* ");
            }
            for(int k = 1; k<=2*(n-i); k++) {
                System.out.print("  ");
            }
            for(int k =1; k<=i; k++){
                System.out.print("* ");
            }
            System.out.println();
        }
       //  NUMBER PYRAMID:
        for(int i = 1; i <= 5; i++){
            for(int j = 1; j<=5-i; j++){
                System.out.print(" ");
            }
            for(int j = 1; j<=i; j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }
      //   PALINDROMIC PATTERN:
        for(int i = 1; i <= 5; i++){
            for(int j = 1; j <= 5-i; j++){
                System.out.print("  ");
            }
            for(int j = i; j >= 1; j--){
                System.out.print(j+" ");
            }
            for(int j = 2; j <=i; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
        // DIAMOND PATTERN:
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 4-i; j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= (i*2)-1; j++) {
                System.out.print("* ");
            }
//            for (int j = 2; j <= i; j++) {
//                System.out.print("* ");
//            }
            System.out.println();
        }
        for (int i = 4; i >= 1; i--) {
            for (int j = 1; j <= 4-i; j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= (i*2)-1; j++) {
                System.out.print("* ");
            }
//            for (int j = 2; j <= i; j++) {
//                System.out.print("* ");
//            }

            System.out.println();
        }
    }
}
