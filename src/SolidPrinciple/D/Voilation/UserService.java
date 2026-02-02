package SolidPrinciple.D.Voilation;

class UserService { // high level module should not dependent of low level module
    private final MySqlDataBase database = new MySqlDataBase();

    public void saveUser() {
        database.connect();
        System.out.println("User saved");
    }
}

