package Programs;
import javax.swing.*;
import java.util.Scanner;

class Pen{
    String color;
    String type;
    public void write(){
        System.out.println("Writing");
        System.out.println("color:"+this.color);
    }
}

class Student1{
    String name;
    int age;
    public Student1(String name, int age){
        this.name=name;
        this.age=age;
    }
    public Student1() {

    }

    void printInfo(){
        System.out.println("Name:"+this.name);
        System.out.println("Age:"+this.age);
    }
    public void printInfo(String name){
        System.out.println("Name:"+name);
    }
    public void printInfo(int age){
        System.out.println("Age:"+age);
    }
    void printInfo(String name,int age){
        System.out.println("Name:"+name);
        System.out.println("Age:"+age);
    }
}

class shape{
    String color;
}
class Triangle extends shape{
    void info(int parameter) {
        System.out.println("The color of the Traingle: " + this.color);
        System.out.println("The size of the Triangle: " + parameter);
    }
    void area(int l, int h){
        System.out.println("The area of the Triangle: " + 0.5*(l*h));
    }
}
class EquilateralTriangle extends Triangle{
    void area(int side){
        System.out.println("The area of the Equilateral Triangle: " + side*side);
    }
}

class bank{
    String name;
    int age;
    private int salary;
    String number;
    boolean eligibility;

    void getSalary(int eSalary){
        this.salary=eSalary;
    }
    void setSalary(){
        if(salary<70000 && age<40){
            salary +=(int) (salary*0.2);
        }
        else{
            salary = 70000;
        }
    }
    void checkEligibility(){
        if(salary>50000 && age >=18){
            eligibility=true;
            System.out.println("You can get a card!!!\nPlease choose the card and proceed to V-KYC to get the card");
        }else {
            eligibility=false;
            System.out.println("You are not eligible for a card right now.\nKindly try again in 6 months!!!");
        }
    }

    void bankInfo() {
        System.out.println("The name of Account Holder: " + this.name);
        System.out.println("The age of Account Holder: " + age);
        System.out.println("The salary of Account Holder: " + this.salary);
        if(salary>=70000){
            System.out.println("And you are already having the best salary we can provide, So");
        }
    }
}
class cards{
    int limit;
    int choice;
    String[] cardName = {"Airtel Axis,","Flipkart Axis,", "Axis Neo,","Axis Privilege,","Axis MyZone"};
}


public class OOPApnaCollege {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //********** PEN CLASS ************

//        Pen pen1 = new Pen();
//        pen1.color = "blue";
//        pen1.type = "BallPoint";
//        pen1.write();
//
//        Pen pen2 = new Pen();
//        pen2.color = "red";
//        pen2.type = "BallPoint";
//        pen2.write();

        //******** STUDENT CLASS *********

//        Student1 s1 = new Student1();
//        s1.name = "Alok";
//        s1.age = 23;
//        s1.printInfo();
//        s1.printInfo("Rahul");
//        s1.printInfo(15);
//        s1.printInfo("Aman", 18);

        //********* SHAPE CLASS ***********

//        Triangle t1 = new Triangle();
//        t1.color = "blue";
//        t1.info(23);
//        t1.area(3,2);
//
//        EquilateralTriangle e1 = new EquilateralTriangle();
//        e1.area(3,3);

//        EquilateralTriangle e2 = new EquilateralTriangle();
//        e2.area(sc.nextInt());

        //*********** BANK CLASS *************

        bank account1 = new bank();
        System.out.print("Please enter the name of Account Holder: ");
        account1.name = sc.nextLine();
        System.out.print("Please enter the age of Account Holder: ");
        account1.age = sc.nextInt();
        System.out.print("Please enter the Salary of Account Holder: ");
        account1.getSalary(sc.nextInt());
        sc.nextLine();
        System.out.print("Please enter your Mobile Number: ");
        account1.number = sc.nextLine();
        String last4Digit = account1.number.substring(6);
        System.out.println("**************************************************************");
        account1.setSalary();
        account1.bankInfo();
        account1.checkEligibility();
        System.out.println("**************************************************************");
        if (account1.eligibility) {
            cards application = new cards();
            String[] s = application.cardName;
            for (int i = 0; i < application.cardName.length; i++) {
                System.out.println((i + 1)+"." + s[i]);
            }
            System.out.print("Choose any card: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("You chose Airtel Axis Bank Credit Card\nThank You for Showing interest in Axis Bank Credit Cards\nYou will get an sms on your number xxxxxx" + last4Digit + " soon to complete the application");
                    break;
                case 2:
                    System.out.println("You chose Flipkart Axis Bank Credit Card\nThank You for Showing interest in Axis Bank Credit Cards\nYou will get an sms on your number xxxxxx" + last4Digit + " soon to complete the application");
                    break;
                case 3:
                    System.out.println("You chose Axis Bank Neo Credit Card\nThank You for Showing interest in Axis Bank Credit Cards\nYou will get an sms soon on your number xxxxxx" + last4Digit + " to complete the application");
                    break;
                case 4:
                    System.out.println("You chose Axis Bank Privilege Credit Card\nThank You for Showing interest in Axis Bank Credit Cards\nYou will get an sms on your number xxxxxx" + last4Digit + " soon to complete the application");
                    break;
                case 5:
                    System.out.println("You chose Axis Bank MyZone Credit Card\nThank You for Showing interest in Axis Bank Credit Cards\nYou will get an sms soon on your number xxxxxx" + last4Digit + " to complete the application");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
