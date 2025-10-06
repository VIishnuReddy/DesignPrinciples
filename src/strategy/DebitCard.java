package strategy;

public class DebitCard implements Mode{

    private int cardNumber;

    public DebitCard(int cardNumber){
        this.cardNumber=cardNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.print(amount+ " payment through Debit card "+ cardNumber);
    }
}
