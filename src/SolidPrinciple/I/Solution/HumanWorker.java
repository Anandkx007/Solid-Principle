package SolidPrinciple.I.Solution;

public class HumanWorker implements EatAble, Salaried, WorkAble{
    @Override
    public void eat() {
        System.out.println("Human is eating");
    }

    @Override
    public void getSalary() {

        System.out.println("Human get salary");

    }

    @Override
    public void work() {

        System.out.println("Human is working");

    }
}
