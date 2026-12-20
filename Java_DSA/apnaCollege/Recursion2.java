package apnaCollege;

public class Recursion2 {

    static int count = 0;
    public static void towerOfHanoi(int n, String src, String hlp, String dest){
        if(n==1){
            count++;
            System.out.println("Step:"+count+" Transfer disk " +n+ " From "+src+" to "+ dest);
            return;
        }
        towerOfHanoi(n-1, src, dest, hlp);
        count++;
        System.out.println("Step:"+count+" Transfer disk " +n+ " From "+src+" to "+ dest);
        towerOfHanoi(n-1, hlp, src,dest);
    }

    static void Reverse(String str, int a){
        if(a<0){
            return;
        }
        System.out.print(str.charAt(a));
        Reverse(str,a-1);
    }
    static void Reverse(String str){
        Reverse(str, str.length()-1);
    }

    static int first = -1;
    static int last = -1;
    public static void findOccur(String str, int idx, char element){
        if(idx==str.length()){
            System.out.println(element + " occured at first index is "+first);
            System.out.println( element + " occured at last index is "+last);
            return;
        }
        if(str.charAt(idx)== element){
            if(first==-1){
                first=idx;
            }else{
                last=idx;
            }
        }
        findOccur(str,idx+1,element);
    }
    public static void findOccur(String str, char element){
        findOccur(str,0, element);
    }

    static void checkArray(int[] arr, int idx){
        if(idx==arr.length-1){
            System.out.println("Sorted");
            return;
        }

        if(arr[idx]>=arr[idx+1]){
            System.out.println("Not sorted");
            return;
        }
        checkArray(arr, idx+1);
    }
    static void checkArray(int[] arr){
        checkArray(arr,0);
    }

    static int counter = 0;
    public static void shiftingElement(String str, int idx, char element){

        if(idx == str.length() ){
            for(int i = 1; i<=counter; i++){
                System.out.print(element);
            }
            return;
        }
        if(str.charAt(idx)==element) {
            counter++;
        } else{
            System.out.print(str.charAt(idx));
        }
        shiftingElement(str,idx+1,element);
    }
    public static void shiftingElement(String str, char element){
        shiftingElement(str, 0,element);
    }

    public static boolean[] map = new boolean[26];
    public static void removeDuplicates(String str, int idx, String newString){
        if(idx==str.length()){
            System.out.println(newString);
            return;
        }
        char currentChar = str.charAt(idx);
        if(map[currentChar-'a']){
            removeDuplicates(str, idx+1, newString);
        }else{
            newString += currentChar;
            map[currentChar-'a']=true;
            removeDuplicates(str,idx+1,newString);
        }
    }


    public static void main(String[] args){

//        towerOfHanoi(10,"src","hlp","dst");

//        Reverse("Hello");

//        findOccur("baabaacrdar",'a');

//        int[] arr = {1,2,3,4};
//        checkArray(arr);

//        shiftingElement("axbcxxd",'x');

        String str = "abcacdab";
        removeDuplicates(str,0,"");





    }
}


