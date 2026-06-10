import java.util.Scanner;

public class BankManagementSystem {

    static String accountHolder = "";
    static int accountNumber = 0;
    static double balance = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Display Account Details");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Account Holder Name: ");
                    accountHolder = sc.nextLine();

                    System.out.print("Enter Account Number: ");
                    accountNumber = sc.nextInt();

                    System.out.print("Enter Initial Balance: ");
                    balance = sc.nextDouble();

                    System.out.println("Account Created Successfully!");
                    break;

                case 2:
                    System.out.print("Enter Deposit Amount: ");
                    double deposit = sc.nextDouble();

                    balance += deposit;

                    System.out.println("Money Deposited Successfully!");
                    break;

                case 3:
                    System.out.print("Enter Withdrawal Amount: ");
                    double withdraw = sc.nextDouble();

                    if (withdraw <= balance) {
                        balance -= withdraw;
                        System.out.println("Withdrawal Successful!");
                    } else {
                        System.out.println("Insufficient Balance!");
                    }
                    break;

                case 4:
                    System.out.println("Current Balance: ₹" + balance);
                    break;

                case 5:
                    System.out.println("\n===== ACCOUNT DETAILS =====");
                    System.out.println("Account Holder: " + accountHolder);
                    System.out.println("Account Number: " + accountNumber);
                    System.out.println("Balance: ₹" + balance);
                    break;

                case 6:
                    System.out.println("Thank You For Using Bank Management System!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}