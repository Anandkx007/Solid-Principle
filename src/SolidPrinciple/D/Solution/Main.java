package SolidPrinciple.D.Solution;

public class Main {

    public static void main(String[] args){

        UserService userService = new UserService(new MySqlDatabase());
        userService.saveUser();
    }
}
