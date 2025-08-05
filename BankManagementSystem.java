 
    import java.util.*;

class Account {
    private String accountNumber;
    private String name;
    private double balance;

    public Account(String accountNumber, String name, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getName() { return name; }
    public double getBalance() { return balance; }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    public void withdraw(double amount) {
        if(amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient funds!");
        }
    }
}

public class BankManagementSystem {
    private static Map<String, Account> accounts = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while(true) {
            System.out.println("\n--- Bank Management System ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch(choice) {
                case 1: createAccount(); break;
                case 2: deposit(); break;
                case 3: withdraw(); break;
                case 4: checkBalance(); break;
                case 5: System.exit(0);
                default: System.out.println("Invalid option");
            }
        }
    }

    private static void createAccount() {
        System.out.print("Enter Account Number: ");
        String accNo = sc.next();
        System.out.print("Enter Name: ");
        String name = sc.next();
        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();
        Account acc = new Account(accNo, name, balance);
        accounts.put(accNo, acc);
        System.out.println("Account Created Successfully!");
    }

    private static void deposit() {
        System.out.print("Enter Account Number: ");
        String accNo = sc.next();
        if(accounts.containsKey(accNo)) {
            System.out.print("Enter Amount: ");
            double amount = sc.nextDouble();
            accounts.get(accNo).deposit(amount);
        } else {
            System.out.println("Account not found!");
        }
    }

    private static void withdraw() {
        System.out.print("Enter Account Number: ");
        String accNo = sc.next();
        if(accounts.containsKey(accNo)) {
            System.out.print("Enter Amount: ");
            double amount = sc.nextDouble();
            accounts.get(accNo).withdraw(amount);
        } else {
            System.out.println("Account not found!");
        }
    }

    private static void checkBalance() {
        System.out.print("Enter Account Number: ");
        String accNo = sc.next();
        if(accounts.containsKey(accNo)) {
            System.out.println("Balance: " + accounts.get(accNo).getBalance());
        } else {
            System.out.println("Account not found!");
        }
    }
}

