package Programs;
import java.util.*;
public class EmployeeData {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int choice;
        Employee emp = new Employee();
        do{
            System.out.println("\n****EMPLOYEE SALARY PORTAL*****");
            System.out.println("1. Add Employee Details");
            System.out.println("2. View Employee Details");
            System.out.println("3. Exit Program!!!");
            System.out.print("Enter your Choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    emp.name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    emp.age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter father name: ");
                    emp.designation = sc.nextLine();

                    System.out.print("Enter Mobile Number: ");
                    emp.getNumber(sc.nextLong());

                    System.out.print("Enter Salary: ");
                    emp.getSalary(sc.nextInt());
                    emp.setSalary();
                    break;

                case 2:
                    emp.getDetails();
                    break;

                case 3:
                    System.out.println("You chose to Exit");
                    break;

                default:
                    System.out.println("Invalid Choice!!!");
            }
        }while(choice!=3);
    }
}
