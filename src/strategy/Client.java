package strategy;

public class Client {
    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService();

        Mode debit = PaymentFactory.getmode("debit", 456);
        Mode credit = PaymentFactory.getmode("credit", 123);

        paymentService.setPaymentStrategy(debit);
        paymentService.checkout(2000);

        paymentService.setPaymentStrategy(credit);
        paymentService.checkout(3000);

        System.out.println("debug");
    }
}
