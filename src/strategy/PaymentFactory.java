package strategy;

public class PaymentFactory {

   public static Mode getmode(String  mode, int cardNumber){
       if(mode.equalsIgnoreCase("Credit")){
           return new CreditCard(cardNumber);
       } else if(mode.equalsIgnoreCase("debit")){
           return new DebitCard(cardNumber);
       }
       throw new RuntimeException("select a correct option");
   }


}
