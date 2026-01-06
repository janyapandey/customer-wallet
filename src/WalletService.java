import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class WalletService {
    private Wallet wallet;
    private List<Transaction> transactions;

    public WalletService(Wallet wallet) {
        this.wallet = wallet;
        this.transactions = new ArrayList<>();
    }

   public void creditAmount(double amount) throws InvalidAmountException {
    wallet.credit(amount);
    Transaction t = new Transaction("CREDIT", amount);
    transactions.add(t);
    writeToFile(t);
}

public void debitAmount(double amount)
        throws InvalidAmountException, InsufficientBalanceException {
    wallet.debit(amount);
    Transaction t = new Transaction("DEBIT", amount);
    transactions.add(t);
    writeToFile(t);
}


    public void showBalance() {
        System.out.println("Current Wallet Balance: " + wallet.getBalance());
    }
    
 private void writeToFile(Transaction transaction) {
    try (FileWriter writer = new FileWriter("transactions.txt", true)) {
        writer.write(transaction.toString() + System.lineSeparator());
    } catch (IOException e) {
        System.out.println("Error writing transaction to file");
    }
}

    public void showTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }
        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }
}

