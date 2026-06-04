public class BankAccount {
    private int accountNumber;
    private String accountHolderName;
    private int balance;

    public void deposit(int money) {
        this.balance += money;
        System.out.println("YOUR MONEY IS DEPOSITED " + money);
        System.out.println("REMAINING MONEY LEFT IS " + balance);

    }

    public void withdraw(int money) {

        if (balance < money) {
            System.out.println("YOU DONT HAVE THIS MUCH MONEY ");
            System.out.println("REMAINING MONEY LEFT IS " + balance);
        } else {
            this.balance -= money;
            System.out.println("YOU HAVE WITHDRAWN THIS MONEY" + money);
            System.out.println("REMAINING MONEY LEFT IS " + balance);

        }
    }

    public static void main(String[] args) {
        BankAccount b = new BankAccount();
        b.deposit(2000);
        b.withdraw(1000);
        b.accountNumber = 12345;
        b.accountHolderName = "ABHI";
        System.out.println("Account Number: " + b.accountNumber);
        System.out.println("Account Holder Name: " + b.accountHolderName);

    }
}
