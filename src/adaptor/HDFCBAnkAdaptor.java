package adaptor;

import java.util.HashMap;

public class HDFCBAnkAdaptor implements BankInterface{

    HDFCBank hdfcBank= new HDFCBank();

    @Override
    public void register(String accountNumber) {
        hdfcBank.openAccount(accountNumber);
    }

    @Override
    public void sendMoney(String from, String to, double amount) {
    hdfcBank.transferMoney(from,to,amount);
    }

    @Override
    public double checkBalance(String accountNumber) {
        return hdfcBank.getBalance(accountNumber);
    }
}
