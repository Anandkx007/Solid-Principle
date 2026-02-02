package SolidPrinciple.L.Solution;

public class Main {

    public static void main(String[] args){
        CardPayment cardPayment = new CardPayment();
        cardPayment.pay();
        cardPayment.refund();

        CashPayment cashPayment = new CashPayment();
        cashPayment.pay(); //

    }
}
