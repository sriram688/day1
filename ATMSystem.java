
import java.util.Scanner;

abstract class Bank {
    abstract void transaction(double amount);
}

class Account extends Bank {

    String name;
    double balance;
    int pin;

    Account(String name, double balance, int pin) {
        this.name = name;
        this.balance = balance;
        this.pin = pin;
    }
    @Override

    void transaction(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            System.out.println("Rs." + amount + " Withdrawn Successfully");
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Rs." + amount + " Deposited Successfully");
        } else {
            System.out.println("Invalid Amount");
        }
    }

    void transfer(Account receiver, double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            receiver.balance += amount;

            System.out.println("Rs." + amount + " Transferred Successfully");
        } else {
            System.out.println("Transfer Failed");
        }
    }

    void display() {
        System.out.println("Available Balance: Rs." + balance);
    }
    void changePin(int newPin) {
        pin = newPin;
        System.out.println("PIN Changed Successfully");
    }
}

public class ATMSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account user = new Account("Arun", 10000, 1234);

        System.out.println("===== WELCOME TO ATM =====");

        System.out.print("Enter ATM PIN: ");
        int enteredPin = sc.nextInt();

        if (enteredPin != user.pin) {
            System.out.println("Incorrect PIN!");
            System.out.println("Access Denied");
            sc.close();
            return;
        }

        System.out.println("\nLogin Successful!");

        int choice;

        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transfer Money");
            System.out.println("5. Change PIN");
            System.out.println("6. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    user.display();
                    break;

                case 2:
                    System.out.print("Enter Deposit Amount: ");
                    double deposit = sc.nextDouble();
                    user.deposit(deposit);
                    break;

                case 3:
                    System.out.print("Enter Withdraw Amount: ");
                    double withdraw = sc.nextDouble();
                    user.transaction(withdraw);
                    break;

                case 4:
                    System.out.print("Enter Receiver Name: ");
                    sc.nextLine();
                    String receiverName = sc.nextLine();

                    System.out.print("Enter Transfer Amount: ");
                    double amount = sc.nextDouble();

                    Account receiver =
                        new Account(receiverName, 5000, 1111);

                    user.transfer(receiver, amount);

                    System.out.println("Receiver Balance: Rs."
                                       + receiver.balance);
                    break;

                case 5:
                    System.out.print("Enter Current PIN: ");
                    int oldPin = sc.nextInt();

                    if (oldPin == user.pin) {
                        System.out.print("Enter New PIN: ");
                        int newPin = sc.nextInt();

                        if (newPin >= 1000 && newPin <= 9999) {
                            user.changePin(newPin);
                        } else {
                            System.out.println("PIN Must Be 4 Digits");
                        }
                    } else {
                        System.out.println("Wrong Current PIN");
                    }
                    break;

                case 6:
                    System.out.println("Thank You for Using ATM!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 6);

        sc.close();
    }
}
