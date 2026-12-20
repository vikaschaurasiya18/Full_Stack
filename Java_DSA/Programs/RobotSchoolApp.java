package Programs;

public class RobotSchoolApp {
    public static void greetRobot(){
        System.out.println("*************************************");
        System.out.println("        Welcome Programs.Robot!!!");
        System.out.println("*************************************");
    }

    public static void main(String[] args){

//        System.out.println("Robot1 Report Card: ");
//        int[] marks = {85,78,96,78,56};
//        int total  = 0;
//        for(int mark : marks) {
//            total  = total +mark;
//        }
//        System.out.println("Your total marks is: "+ total);
//        double average = (double) total/marks.length;
//        System.out.println("Your average of marks is: "+average);

//        int [][] marks = {
//                {89,65,78,67},
//                {78,98,76,56},
//                {76,87,56,87}
//        };

//        for(int row = 0; row< marks.length; row++){
//            for(int col = 0; col< marks[row].length; col++){
//                System.out.print(marks[row][col]+" ");
//            }
//            System.out.println();
//        }

//        String name = "Bolt";
//        String name2 = "Bolt";
//        System.out.println(name.length());
//        System.out.println(name.charAt(0));
//        System.out.println(name.toUpperCase());
//        System.out.println(name.toLowerCase());
//        System.out.println(name.contains("ol"));
//        System.out.println(name.equalsIgnoreCase("bolt"));
//        name.toUpperCase();
//        System.out.println(name);
//        StringBuilder word = new StringBuilder("code ");
//        word.append("City");
//        word.insert(0, "Welcome to ");
//        word.replace(0,7, "Enter");
//        word.reverse();
//        System.out.println(word);

        for (int i = 1; i<=5; i++){
            greetRobot();
        }
    }
}
