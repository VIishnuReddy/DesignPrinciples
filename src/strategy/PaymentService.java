package strategy;

public class PaymentService {
    private Mode mode;

    public void setPaymentStrategy(Mode mode) {
        this.mode = mode;
    }

    public void checkout(double amount) {
        if (mode == null) {
            System.out.println("No payment strategy selected!");
            return;
        }
        mode.pay(amount);
    }
}
