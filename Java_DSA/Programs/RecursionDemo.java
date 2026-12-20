package Programs;

public class RecursionDemo {
    public static void countDown(int num){
        if(num==11) {
            System.out.println("It's Done!!!");
            return;
        }
        System.out.println(num);
        countDown(num+1);
        System.out.println(num);
    }
    public static void main(String[] args){
        countDown(5);
    }
}