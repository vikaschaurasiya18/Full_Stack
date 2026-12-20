package DSA;

public class BinarySearch {
    public static int binarySearch(int[] numbers,int target){
        int low = 0;
        int high = numbers.length-1;
        int steps = 0;
        while(low<=high){
            steps++;
            int mid = (low+high)/2;
            int guess = numbers[mid];
            System.out.println("Step"+steps+" | Checking: "+guess);
            if(guess == target){
                return mid;
            }else if(guess<target){
                low = mid+1;
            }else{
                high = mid-1;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        int[] numbers = {1,4,23,45,47,59,67,78,88,98};
        int target = 88;
        int index = binarySearch(numbers, target);
        System.out.println("Index for "+target+" is "+index);
    }
}
