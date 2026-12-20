package Programs;

public class Employee {
    private long number;
    private double salary;
    String name;
    int age;
    String designation;
    Employee(){
    }

   void getSalary(int currentSalary) {
       this.salary = currentSalary;
   }

   public void getNumber(Long mobileNumber) {
       this.number = mobileNumber;
   }

   public void setSalary() {
       if(salary<80000 && age<=40) {
           salary += salary*0.2;
           if(salary>80000) {
               salary = 80000;
           }
       } else{
           System.out.println("You are already having the Top salary we can provide!!!");
       }
   }
   void getDetails() {
       if(age<=40) {
           System.out.println("Name: " + name);
           System.out.println("Mobile number: " + number);
           System.out.print("Your latest salary is: " + salary);
       }else{
           System.out.println("So your salary is: " + salary);
       }
   }
}
