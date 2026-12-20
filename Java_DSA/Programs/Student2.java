package Programs;
public class Student2 {
    private String name;
    private int age;
    int salary;



    void setName(String name){
        this.name =name;
    }
    String getName(){
        return name;
    }
    void setAge(int age){
        this.age =age;
    }
    int getAge(){
        return age;
    }
    void increaseAge (){
        if(age<18){
            age++;
        }
    }
    void displayInfo(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
        System.out.println("Salary: "+salary);
    }
}