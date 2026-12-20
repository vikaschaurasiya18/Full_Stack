package Programs;

import java.util.Scanner;

public class methods {
//       public static void greetRobot(String name){
//        System.out.println("Welcome "+name+"!");
//    }

//    public static void printRobot(String name, int batteryLevel){
//        System.out.println("Hi "+ name+"!!");
//        System.out.println("Your batterLevel is: "+ batteryLevel);

//    public static double averageMarks(String name, int total, int subjects){
//        return (double) total / subjects;
//    }

//    public static boolean hasPassed(int marks) {
//    return marks>=40;
//    }
//       public static void show(String name){
//       System.out.println("Programs.Robot Name: "+name);
//       }
//    public static void show(int batterLevel){
//        System.out.println("BatteryLevel: "+batterLevel);
//    }
//    public static void show(String name, int batteryLevel){
//        System.out.println("Programs.Robot Name: "+name+"\n"+"BatteryLevel: "+batteryLevel);
//    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

//        greetRobot("Bolt");
//        greetRobot("Tony");
//        printRobot("bolt",87);
//        printRobot("Tony", 98);

//        double average =  averageMarks( "Programs.Robot", 476,5);
//        System.out.println(average);

//        System.out.print("Enter your marks: ");
//        int marks = sc.nextInt();
//        boolean results = hasPassed(marks);
//        if(results){
//            System.out.println("Passed");
//        }
//        else{
//            System.out.println("Fail");
//        }
//       }
//        show("Bolt", 98);

        StringBuilder report = new StringBuilder();
        for(int num = 1; num<=5; num++){
            report.append(num).append(" ");
        }
        System.out.println(report);


    }
}
