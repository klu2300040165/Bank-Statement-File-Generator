package Hackathon;
import java.util.ArrayList;

public class StatementGenerator {
    private ArrayList<Transaction> transactions;
    private double runningBalance;
    public StatementGenerator() {
        transactions = new ArrayList<>();
        runningBalance = 0;
    }
    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public void readTransactions() {

    }

    public void sortTransactions() {

    }

    public void filterByDate() {

    }

    public void calculateRunningBalance() {

    }

    public void generateStatement() {

    }
}