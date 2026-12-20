package RobotSchool;

public class Robot {
    int id;
    String name;
    int battery;
    int number;

    Robot (int id, String name, int battery) {
        this.id = id;
        this.name = name;
        this.battery = battery;
    }
    Robot (int number) {
        this.number = number;
    }
    Robot(){
    }

    void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Battery: " + battery);
        System.out.println("Number: "+ number);
    }

}
