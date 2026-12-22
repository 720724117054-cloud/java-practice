abstract class RobotModule {
    final int moduleId;

    RobotModule(int id) {
        moduleId = id;
    }

    void initialize() {
        System.out.println("Module " + moduleId + " initialized");
    }

    abstract void executeOperation();
}

class Navigation extends RobotModule {
    Navigation(int id) {
        super(id);
    }

    void executeOperation() {
        System.out.println("Robot is navigating");
    }
}

class ObjectDetection extends RobotModule {
    ObjectDetection(int id) {
        super(id);
    }

    void executeOperation() {
        System.out.println("Robot is detecting objects");
    }
}

class ObstacleAvoidance extends RobotModule {
    ObstacleAvoidance(int id) {
        super(id);
    }

    void executeOperation() {
        System.out.println("Robot is avoiding obstacles");
    }
}

public class Main9 {
    public static void main(String[] args) {
        RobotModule r1 = new Navigation(101);
        RobotModule r2 = new ObjectDetection(102);
        RobotModule r3 = new ObstacleAvoidance(103);

        r1.initialize();
        r1.executeOperation();

        r2.initialize();
        r2.executeOperation();

        r3.initialize();
        r3.executeOperation();
    }
}