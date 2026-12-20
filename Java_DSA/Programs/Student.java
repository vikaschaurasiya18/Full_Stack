package Programs;
public class Student {
    String name;
    int age;

    public Student(){

    }

    public Student(String Sname, int Sage) {
        this.name = Sname;
        this.age = Sage;
    }

    void printDetails() {
        System.out.println("Student name: "+name+" \nAge is: "+age);
    }
}
