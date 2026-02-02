package SolidPrinciple.O.Solution;

public class Main {

    public static void main(String[] args) {
        CardPayment cardPayment = new CardPayment();
        cardPayment.pay();

        UpiPayment upiPayment  = new UpiPayment();
        upiPayment.pay();
    }
}
