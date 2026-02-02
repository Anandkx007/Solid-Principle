package SolidPrinciple.I.Voilation;

public class RobotWorker implements Worker{
    @Override
    public void work() {
        System.out.println("Robot is working");
    }

    @Override
    public void eat() {
        throw new RuntimeException("Robot doesn't eat");
    }

    @Override
    public void getSalary() {
        throw new RuntimeException("Robot do not take salary");
    }
}
