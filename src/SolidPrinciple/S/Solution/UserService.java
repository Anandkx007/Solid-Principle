package SolidPrinciple.S.Solution;

public class UserService {

    UserRepo userRepo;
    EmailService emailService;

    UserService(UserRepo userRepo, EmailService emailService){
        this.userRepo = userRepo;
        this.emailService = emailService;
    }
    public void registerUser(String name){
        System.out.println("Registration logic");
        userRepo.save(name);
        emailService.sendEmail(name);
    }
}
