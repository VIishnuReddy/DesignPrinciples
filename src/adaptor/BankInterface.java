package adaptor;

public interface BankInterface {
    public void register(String accountNumber);
    public void sendMoney(String from, String to, double amount);
    public double checkBalance(String accountNumber);
}
