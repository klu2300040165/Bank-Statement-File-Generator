package Hackathon;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class BankReport {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Customer Details (Hardcoded)
        int customerId = 101;
        String customerName = "Anupriya";
        String accountNumber = "1234567890";
        double openingBalance = 50000;

        // Transaction Details (Hardcoded)
        int[] transactionId = {1, 2, 3, 4};

        String[] date = {
                "01-06-2026",
                "03-06-2026",
                "03-06-2026",
                "08-06-2026"
        };

        String[] type = {
                "Deposit",
                "Withdraw",
                "Deposit",
                "Withdraw"
        };

        double[] amount = {
                10000,
                2000,
                5000,
                1500
        };

        String[] description = {
                "Salary",
                "Shopping",
                "Bonus",
                "Recharge"
        };

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        int choice;

        do {

            System.out.println("\n========== BANK REPORT MENU ==========");
            System.out.println("1. Display Customer Details");
            System.out.println("2. Display All Transactions");
            System.out.println("3. Search Transaction by ID");
            System.out.println("4. Search Transaction by Date");
            System.out.println("5. Search Transactions Between Dates");
            System.out.println("6. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("\n========== CUSTOMER DETAILS ==========");
                    System.out.println("Customer ID      : " + customerId);
                    System.out.println("Customer Name    : " + customerName);
                    System.out.println("Account Number   : " + accountNumber);
                    System.out.println("Opening Balance  : " + openingBalance);

                    break;

                case 2:

                    System.out.println("\n========== ALL TRANSACTIONS ==========");

                    for (int i = 0; i < transactionId.length; i++) {

                        System.out.println("Transaction ID : " + transactionId[i]);
                        System.out.println("Date           : " + date[i]);
                        System.out.println("Type           : " + type[i]);
                        System.out.println("Amount         : " + amount[i]);
                        System.out.println("Description    : " + description[i]);
                        System.out.println("------------------------------------");
                    }

                    break;

                case 3:

                    System.out.print("Enter Transaction ID: ");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for (int i = 0; i < transactionId.length; i++) {

                        if (transactionId[i] == searchId) {

                            System.out.println("\nTransaction Found");
                            System.out.println("Transaction ID : " + transactionId[i]);
                            System.out.println("Date           : " + date[i]);
                            System.out.println("Type           : " + type[i]);
                            System.out.println("Amount         : " + amount[i]);
                            System.out.println("Description    : " + description[i]);

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Transaction ID not found.");
                    }

                    break;

                case 4:

                    sc.nextLine();

                    System.out.print("Enter Date (dd-MM-yyyy): ");
                    String searchDate = sc.nextLine();

                    int count = 0;

                    System.out.println();

                    for (int i = 0; i < date.length; i++) {

                        if (date[i].equals(searchDate)) {

                            System.out.println("Transaction ID : " + transactionId[i]);
                            System.out.println("Date           : " + date[i]);
                            System.out.println("Type           : " + type[i]);
                            System.out.println("Amount         : " + amount[i]);
                            System.out.println("Description    : " + description[i]);
                            System.out.println("------------------------------------");

                            count++;
                        }
                    }
                    System.out.println("Total count : " + count);

                    if (count == 0) {
                        System.out.println("No Transactions Found.");
                    }

                    break;

                case 5:

                    sc.nextLine();

                    System.out.print("Enter From Date (dd-MM-yyyy): ");
                    String from = sc.nextLine();

                    System.out.print("Enter To Date (dd-MM-yyyy): ");
                    String to = sc.nextLine();

                    LocalDate fromDate = LocalDate.parse(from, formatter);
                    LocalDate toDate = LocalDate.parse(to, formatter);

                    int total = 0;

                    System.out.println();

                    for (int i = 0; i < date.length; i++) {

                        LocalDate current = LocalDate.parse(date[i], formatter);

                        if ((current.isEqual(fromDate) || current.isAfter(fromDate))
                                && (current.isEqual(toDate) || current.isBefore(toDate))) {

                            System.out.println("Transaction ID : " + transactionId[i]);
                            System.out.println("Date           : " + date[i]);
                            System.out.println("Type           : " + type[i]);
                            System.out.println("Amount         : " + amount[i]);
                            System.out.println("Description    : " + description[i]);
                            System.out.println("------------------------------------");

                            total++;
                        }
                    }

                    if (total == 0) {
                        System.out.println("No Transactions Found.");
                    } else {
                        System.out.println("Total Transactions : " + total);
                    }

                    break;

                case 6:

                    System.out.println("Thank You!");
                    break;

                default:

                    System.out.println("Invalid Choice.");

            }

        } while (choice != 6);

        sc.close();
    }
}