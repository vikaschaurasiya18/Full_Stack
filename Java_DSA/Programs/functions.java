package Programs;

public class functions {
    public static void main(String[] args) {
        int[] marks = {80,85,67};
        int total = total(marks);
        double average = average(total, marks.length);
        System.out.println(total);
        System.out.println(average);

    }
    public static int total(int[] marks) {
        int total = 0;
        for (int i = 0; i < marks.length; i++) {
            total+=marks[i];
        }
        return total;
    }
    public static double average(int total, int subjects){
        return (double) total/subjects;
    }
}
