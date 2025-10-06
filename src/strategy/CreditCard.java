package strategy;

public class CreditCard implements  Mode{
    private int cardNumber;

    public CreditCard(int cardNumber){
        this.cardNumber=cardNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.println(amount+" paid using credit card"+ cardNumber);
    }
}
