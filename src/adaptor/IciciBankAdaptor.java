package adaptor;

public class IciciBankAdaptor implements BankInterface{

    ICICIBank iciciBank = new ICICIBank();
    @Override
    public void register(String accountNumber) {
        iciciBank.openAccount(accountNumber);
    }

    @Override
    public void sendMoney(String from, String to, double amount) {
        iciciBank.transferMoney(from,to,amount);
    }

    @Override
    public double checkBalance(String accountNumber) {
        return iciciBank.getBalance(accountNumber);
    }
}
