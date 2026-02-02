package SolidPrinciple.O.Voilation;

public class PaymentService {

    public void apply(String paymentType){

        if(paymentType.equals("UPI")){
            System.out.println("Do upi thing");
        }
        else if (paymentType.equals("CARD")){
            System.out.println("Do card thing");
        }
        else{
            System.out.println("Payment Type Not Defined");
        }

    }
}
