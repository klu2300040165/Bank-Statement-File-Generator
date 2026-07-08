package Hackathon;

public class Transaction {

    private int transactionId;
    private String date;
    private String type;
    private double amount;
    private String description;

    public Transaction(int transactionId, String date,
                       String type, double amount,
                       String description) {

        this.transactionId = transactionId;
        this.date = date;
        this.type = type;
        this.amount = amount;
        this.description = description;
    }

    // Getter Methods
    public int getTransactionId() {
        return transactionId;
    }

    public String getDate() {
        return date;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    // Display Transaction
    public void displayTransaction() {
        System.out.println("Transaction ID : " + transactionId);
        System.out.println("Date           : " + date);
        System.out.println("Type           : " + type);
        System.out.println("Amount         : " + amount);
        System.out.println("Description    : " + description);
    }

    // Exception Handling Method
    public void checkTransactionId(int id) throws Exception {

        if (this.transactionId != id) {
            throw new Exception("Transaction ID not found.");
        }

        System.out.println("Transaction ID found.");
    }
}