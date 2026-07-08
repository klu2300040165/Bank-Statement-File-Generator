package Hackathon;
public class customer {
    private int customerId;
    private String customerName;
    private String accountNumber;
    private double openingBalance;
    public customer(int customerId, String customerName,
                    String accountNumber, double openingBalance) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.accountNumber = accountNumber;
        this.openingBalance = openingBalance;
    }
    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getOpeningBalance() {
        return openingBalance;
    }

    public void displayCustomer() {
        System.out.println("Customer ID : " + customerId);
        System.out.println("Customer Name : " + customerName);
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Opening Balance : " + openingBalance);
    }
}