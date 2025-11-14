package Bank;

class Bank {

    double amount;

    Bank(double amount) {
        this.amount = amount;
    }

    void withdraw(double withdrawalAmount) {

        String message = (withdrawalAmount <= amount)
                ? "Withdrawal successful"
                : "Insufficient balance";

        System.out.println(message);

        if (withdrawalAmount <= amount) {
            amount -= withdrawalAmount;
        }
    }

    void deposit(double depositAmount) {
        amount += depositAmount;
    }
}

public class BankExample {

    public static void main(String[] args) {

        Bank b = new Bank(10000);    // constructor → amount = 10000

        b.withdraw(3000);            // withdraw 3000

        b.deposit(5000);             // deposit 5000

        System.out.println("Total Balance: " + b.amount);
    }
}


