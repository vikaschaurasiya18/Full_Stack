package DSA;

public class BruteForceSum {
    public static void main(String[] args){
        int[] numbers = {10, 1, 5, 1, 3, 2, 7,9};

          // NESTED LOOP-BRUTE FORCE *************
//        int k = 3;
//        int maxSum = 0;
//
//        for(int i = 0; i<=numbers.length-k; i++){
//            int sum = 0;
//            for(int j = i; j<k+i; j++) {
//                sum += numbers[j];
//            }
//            if(sum>maxSum) {
//                maxSum = sum;
//            }
//
//        }
//        System.out.println("The MaxSum of three consecutive numbers are: "+ maxSum);

        //SLIDING WINDOW **************

        int k = 3;
        int maxSum = 0;
        int windowSum = 0;
        for(int i =0; i<k; i++){
            windowSum+= numbers[i];
            if(maxSum<windowSum){
                maxSum = windowSum;
            }
        }
        for(int i =0; i<numbers.length-k; i++){
            windowSum = windowSum-numbers[i] +numbers[i+k];
            if(maxSum<windowSum){
                maxSum = windowSum;
            }
        }
        System.out.println("MaxSum: "+ maxSum);
    }
}
