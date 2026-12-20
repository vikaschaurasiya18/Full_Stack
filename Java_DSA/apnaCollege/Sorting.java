package apnaCollege;
public class Sorting {
    public static void main(String[] args) {
        int arr[] = {12,14,7,34,86,3,15};
        System.out.println("Before Sorting: ");
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        // BUBBLE SORT
        for(int i = 0; i< arr.length-1; i++){
            for(int j = 0; j<arr.length-i-1; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j+1];
                    arr[j+1] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        System.out.println("\nAfter Sorting: ");
        for(int i = 0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

//   ********* BUBBLE SORTING ***************

        for(int i = 0; i<arr.length-1; i++){
            for(int j = 0; j<arr.length-i-1; j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        System.out.println("\nAfter Sorting: ");

        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
//   *********** SELECTION SORTING *************

        for(int i = 0; i<arr.length-1; i++){
            int smallest = i;
            for(int j = i+1; j<arr.length; j++){
                if(arr[smallest]<arr[j]){
                    smallest = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[smallest];
            arr[smallest] = temp;
        }

        System.out.println("\nAfter Sorting: ");
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }
}