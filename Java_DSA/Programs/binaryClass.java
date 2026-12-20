package Programs;

public class binaryClass {
    public static void search() {
        int[] arr = {10, 12, 14, 16, 16, 18, 20, 25, 34, 46, 78};
        System.out.println(arr.length);
        int low = 0, high = arr.length - 1;
        int target = 20;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == target) {
                System.out.println(("The number is at: " + mid));
                return;
            } else if (arr[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        System.out.println(("Number not found!!!"));
    }
    public static void main(String[] args) {
        search();

    }
}

