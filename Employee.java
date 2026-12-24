import java.util.Scanner;

class Employee {
    String name;
    double salary;

    void getDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Name: ");
        name = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        salary = sc.nextDouble();
    }
}

class Department extends Employee {

    void calculate() {
        double bonus = salary * 0.20;
        double allowance = salary * 0.10;
        double total = salary + bonus + allowance;

        System.out.println("\nDepartment Details");
        System.out.println("Name: " + name);
        System.out.println("Bonus: " + bonus);
        System.out.println("Allowance: " + allowance);
        System.out.println("Total Salary: " + total);
    }
}

class Salary extends Employee {

    void calculate() {
        double bonus = salary * 0.15;
        double allowance = salary * 0.10;
        double total = salary + bonus + allowance;

        System.out.println("\nSalary Details");
        System.out.println("Name: " + name);
        System.out.println("Bonus: " + bonus);
        System.out.println("Allowance: " + allowance);
        System.out.println("Total Salary: " + total);
    }
}

class EmplayeeDeatails {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Department");
        System.out.println("2. Salary");

        System.out.print("Choose Option: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {
            Department d = new Department();
            d.getDetails();
            d.calculate();
        }
        else if (choice == 2) {
            Salary s = new Salary();
            s.getDetails();
            s.calculate();
        }
        else {
            System.out.println("Invalid Choice");
        }
    }
}