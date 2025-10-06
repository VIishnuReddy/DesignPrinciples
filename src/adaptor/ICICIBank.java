package adaptor;

import java.util.HashMap;

public class ICICIBank {
    private HashMap<String, Double> accounts = new HashMap<>();

    public void openAccount(String accountNumber){
        accounts.put(accountNumber,3000.00);
    }
    public void transferMoney(String from, String to, double amount) {
        if (accounts.containsKey(from) && accounts.containsKey(to)) {
            double fromBal = accounts.get(from);
            if (fromBal >= amount) {
                accounts.put(from, fromBal - amount);
                accounts.put(to, accounts.get(to) + amount);
                System.out.println("✅ ICICI: ₹" + amount + " transferred from " + from + " to " + to);
            } else {
                System.out.println("❌ ICICI: Insufficient funds in " + from);
            }
        } else {
            System.out.println("❌ ICICI: Invalid account details");
        }
    }

    public double getBalance(String accountNumber) {
        return accounts.getOrDefault(accountNumber, 0.0);
    }
}
