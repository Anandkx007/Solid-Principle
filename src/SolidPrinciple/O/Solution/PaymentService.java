package SolidPrinciple.O.Solution;

public class PaymentService { // closed for modification
    public void processPayment(Payment payment){
        payment.pay();
    }
}
