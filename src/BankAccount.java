public class BankAccount {
    private String AccountHolder;
    private int balance;

    public BankAccount(String AccountHolder, int balance){
        this.AccountHolder = AccountHolder;
        this.balance = balance;
    }

    public String getAccountHolder() {
        return AccountHolder;
    }

    public void setAccountHolder(String AccountHolder) {
        this.AccountHolder = AccountHolder;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public int DepositMoney(int money){
        if(money <= 0) {
            System.out.println("Invalid amount. Please enter a positive value.");
            return 0;
        } else {
            this.balance += money;
            System.out.println("Successfully deposited: " + money);
            return money;
        }
    };

    public int withdrawMoney(int money){
        if(money <= 0) {
            System.out.println("Invalid amount. Please enter a positive value.");
            return 0;
        } else if (money > this.balance) {
            System.out.println("Insufficient funds. Withdrawal failed.");
            return 0;
        }
        this.balance -= money;
        System.out.println("Successfully withdrew: " + money);
        return money;
    }
}
