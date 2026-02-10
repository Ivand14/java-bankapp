import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the Bank Application!");
        Scanner scanner = new Scanner(System.in);

        System.out.print("Please enter the account holder's name: ");
        String accountHolder = scanner.nextLine();
        System.out.println("Creating bank account for " + accountHolder);

        System.out.println("Please enter the initial balance: ");
        int initialBalance = scanner.nextInt();

        BankAccount bankAccount = new BankAccount(accountHolder, initialBalance);
        BankApp bankApp = new BankApp(bankAccount);

        bankApp.startApp();

    }

}