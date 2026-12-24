import java.util.Scanner;

abstract class Bank {
    abstract void transaction(double amount);
}

class Account extends Bank {
    String name;
    double balance;

    Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }
      @Override
    void transaction(double amount) {
        if (balance >= amount && amount > 0) {
            balance = balance - amount;
            System.out.println(name + " sent Rs." + amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    void receive(double amount) {
        balance = balance + amount;
        System.out.println(name + " received Rs." + amount);
    }

    void display() {
        System.out.println(name + " Balance: Rs." + balance);
    }
}
public class BankSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Sender Name: ");
        String sname = sc.nextLine();

        System.out.print("Enter Sender Balance: ");
        double sbalance = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter Receiver Name: ");
        String rname = sc.nextLine();

        System.out.print("Enter Receiver Balance: ");
        double rbalance = sc.nextDouble();

        System.out.print("Enter Transfer Amount: ");
        double amount = sc.nextDouble();

        Account sender = new Account(sname, sbalance);
        Account receiver = new Account(rname, rbalance);

        System.out.println("\n--- Bank Transaction ---");

        if (amount > 0 && sender.balance >= amount) {
            sender.transaction(amount);
            receiver.receive(amount);
        } else {
            System.out.println("Transaction Failed");
        }

        System.out.println("\n--- Account Details ---");
        sender.display();
        receiver.display();

        sc.close();
    }
}


