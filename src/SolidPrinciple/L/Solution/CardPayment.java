package SolidPrinciple.L.Solution;

public class CardPayment implements Payment, RefundablePayment{

    public void pay(){
        System.out.println("Card Payment Processed");
    }

    public void refund(){
        System.out.println("Card Payment Refund Success");
    }
}
