package SolidPrinciple.D.Solution;

public class MySqlDatabase implements Database{
    @Override
    public void connect() {
        System.out.println("MySql DataBase Connected");
    }
}
