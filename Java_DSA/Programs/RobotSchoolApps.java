package Programs;

public class RobotSchoolApps {
    public static void main(String[] args){
        Robot robot1 = new Robot("Bolt", 87, new int[]{87,78,56});
        Robot robot2 = new Robot("Spark",98, new int[]{65,98,76});
        System.out.println(robot1);
        System.out.println(robot2);
    }
}
