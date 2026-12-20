package apnaCollege;

import java.util.Scanner;

public class Strings_StringBuilder {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

////        *********************STRINGS*************************

//        String name1 = "hello";
//        String name2 = "wello";
//        System.out.println(name1.compareTo(name2));

//        int size = sc.nextInt();
//        int totalLength = 0;
//        String arr[] = new String[size];
//        for(int i = 0; i<size; i++){
//            arr[i]= sc.nextLine();
//            totalLength += arr[i].length();
//        }
//        System.out.println(totalLength);

//        String str = sc.nextLine();
//        String result = "";
//        for(int i=0;i<str.length();i++) {
//            if (str.charAt(i) == 'e') {
//                result += 'i';
//            } else {
//                result += str.charAt(i);
//            }
//        }
//        System.out.println(result);

//        String email = sc.nextLine();
//        String username = "";
//        for(int i =0; i<email.length(); i++){
//            if(email.charAt(i)=='@'){
//                break;
//            }else{
//                username += email.charAt(i);
//            }
//        }
//        System.out.println(username);


////       ****************STRING BUILDER**************************

//         StringBuilder sb = new StringBuilder("Tony");
//         System.out.println(sb);
//         System.out.println(sb.charAt(0));
//         sb.setCharAt(0, 'P');
//         System.out.println(sb);
//         sb.insert(2,'n');
//         System.out.println(sb);
//         sb.delete(2,5);
//         System.out.println(sb);
//         sb.insert(2,'y');
//         System.out.println(sb);

//         StringBuilder sb2 = new StringBuilder("h");
//         sb2.append("e");
//         sb2.append("l");
//         sb2.append("l");
//         sb2.append("o");
//         System.out.println(sb2);

////       ******* REVERSING A STRING ******

//        String str = sc.nextLine();
//        String reverse = "";
//        for(int i =str.length()-1; i>=0; i--){
//            reverse += str.charAt(i);
//        }
//        System.out.println(reverse);
//
//        if(str.compareTo(reverse)==0){
//            System.out.println("Palindrome");
//        }else{
//            System.out.println("Not a palindrome");
//        }

//        StringBuilder sb = new StringBuilder("hello");
//        for(int i = 0; i<sb.length()/2; i++){
//            int front = i;
//            int back = sb.length()-1-i;
//            char frontChar = sb.charAt(front);
//            char backChar = sb.charAt(back);
//            sb.setCharAt(front, backChar );
//            sb.setCharAt(back, frontChar);
//        }
//        System.out.println(sb);


    }
}
