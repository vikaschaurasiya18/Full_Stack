package Programs;
public class StringBuilderAndAfterClasses {
    public static void main(String[] args) {

//        String str ="Hello";
//        String reverse = "";
//        for (int i=str.length()-1;i>=0;i--) {
//            reverse = reverse + str.charAt(i);
//        }
//        System.out.println(reverse);

        // ************ USING STRING BUILDER **************************
        StringBuilder sb = new StringBuilder("Hello");
        for(int i = 0;i<sb.length()/2;i++){
            int front = i;
            int back = sb.length()-i-1;
            char frontChar = sb.charAt(front);
            char backChar = sb.charAt(back);
            sb.setCharAt(front,backChar);
            sb.setCharAt(back,frontChar);
        }
        System.out.println(sb);
    }
}
