package Hackathon;
public class BankStatement {
    private double openingBalance;
    private double closingBalance;
    private double totalDeposits;
    private double totalWithdrawals;
    
    public BankStatement(double openingBalance,
                         double closingBalance,
                         double totalDeposits,
                         double totalWithdrawals) {

        this.openingBalance = openingBalance;
        this.closingBalance = closingBalance;
        this.totalDeposits = totalDeposits;
        this.totalWithdrawals = totalWithdrawals;
    }
    public double getOpeningBalance() {
        return openingBalance;
    }

    public double getClosingBalance() {
        return closingBalance;
    }

    public double getTotalDeposits() {
        return totalDeposits;
    }

    public double getTotalWithdrawals() {
        return totalWithdrawals;
    }

    public void calculateTotals() {

    }

    public void printStatement() {

    }
}