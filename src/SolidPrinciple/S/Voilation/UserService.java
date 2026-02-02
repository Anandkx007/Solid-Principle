package SolidPrinciple.S.Voilation;

public class UserService {

    public void registerUser(String name){

        //bussiness logic
        System.out.println("Register User with name " + name);

        // DataBase logic
        saveToDb();

        // email logic
        sendEmail();
    }

    private void saveToDb(){
        System.out.println("Saving to DataBase");
    }

    private void sendEmail(){
        System.out.println("Sending Email");
    }


}
