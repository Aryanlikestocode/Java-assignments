abstract class BankAccount {
    String accountNumber;
    double balance;

    BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.println("Account " + accountNumber + " balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Cannot withdraw. Insufficient balance.");
        }
    }
}

class CurrentAccount extends BankAccount {
    double overdraftLimit = 10000;

    CurrentAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    void withdraw(double amount) {
        if (amount <= balance + overdraftLimit) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Cannot withdraw. Overdraft limit exceeded.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount("SA123", 5000);
        CurrentAccount ca = new CurrentAccount("CA456", 3000);

        sa.deposit(2000);
        sa.withdraw(6000);
        sa.withdraw(4000);

        ca.deposit(2000);
        ca.withdraw(12000);
        ca.withdraw(5000);

        sa.displayBalance();
        ca.displayBalance();
    }
}
