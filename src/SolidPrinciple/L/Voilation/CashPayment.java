package SolidPrinciple.L.Voilation;

public class CashPayment extends Payment{

    @Override
    public void pay(){
       throw new RuntimeException();
    }
}
