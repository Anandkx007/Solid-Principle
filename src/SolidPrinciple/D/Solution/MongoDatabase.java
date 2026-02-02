package SolidPrinciple.D.Solution;

public class MongoDatabase implements Database{
    @Override
    public void connect() {
        System.out.println("Mongo DataBase Connected");
    }
}
