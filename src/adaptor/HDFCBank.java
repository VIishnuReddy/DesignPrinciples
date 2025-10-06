package adaptor;

import java.util.HashMap;

public class HDFCBank {
  private HashMap<String, Double> accounts = new HashMap<>();

  public void openAccount(String accountNumber){
      accounts.put(accountNumber,5000.00);
  }
    public void transferMoney(String from, String to, double amount) {
        if (accounts.containsKey(from) && accounts.containsKey(to)) {
            double fromBal = accounts.get(from);
            if (fromBal >= amount) {
                accounts.put(from, fromBal - amount);
                accounts.put(to, accounts.get(to) + amount);
                System.out.println("✅ HDFC: ₹" + amount + " transferred from " + from + " to " + to);
            } else {
                System.out.println("❌ HDFC: Insufficient funds in " + from);
            }
        } else {
            System.out.println("❌ HDFC: Invalid account details");
        }
    }

    public double getBalance(String accountNumber) {
        return accounts.getOrDefault(accountNumber, 0.0);
    }
}

