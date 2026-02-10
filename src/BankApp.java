import java.util.Scanner;

public class BankApp {
    private final BankAccount bankAccount;
    Scanner scanner = new Scanner(System.in);

    public BankApp(BankAccount bankAccount) {
        this.bankAccount = bankAccount;
    }

    public void displayMenu(String options){
        switch (options) {
            case "a":
                System.out.println("Enter the amount to deposit:");
                int depositAmount = scanner.nextInt();
                scanner.nextLine();
                int deposited = bankAccount.DepositMoney(depositAmount);
                break;
            case "b":
                System.out.println("Enter the amount to withdraw:");
                int withdrawAmount = scanner.nextInt();
                scanner.nextLine();
                int withdrawn = bankAccount.withdrawMoney(withdrawAmount);
                break;
            case  "c":
                System.out.println("Account Holder: " + bankAccount.getAccountHolder());
                System.out.println("Current Balance: " + bankAccount.getBalance());
                break;
            default:
                System.out.println("Invalid option. Please select a valid option.");
                break;
        }
    }

    public void startApp() {
        while (true) {
            System.out.println("\n--- BANK MENU ---");
            System.out.println("a) Deposit money");
            System.out.println("b) Withdraw money");
            System.out.println("c) Show balance");
            System.out.println("x) Exit");

            System.out.print("Choose an option: ");
            String option = scanner.nextLine();

            if (option.equalsIgnoreCase("x")) {
                System.out.println("Goodbye!");
                break;
            }

            displayMenu(option);
        }
    }
}
