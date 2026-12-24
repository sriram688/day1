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