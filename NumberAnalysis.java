import java.util.Scanner;

public class NumberAnalysis {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int temp = Math.abs(num);
        int original = temp;
        int sum = 0;
        int reverse = 0;

        // Even or Odd
        if (num % 2 == 0)
            System.out.println("Even Number");
        else
            System.out.println("Odd Number");

        // Positive, Negative or Zero
        if (num > 0)
            System.out.println("Positive Number");
        else if (num < 0)
            System.out.println("Negative Number");
        else
            System.out.println("Zero");

        // Sum of digits and Reverse
        while (temp > 0) {
            int digit = temp % 10;
            sum += digit;
            reverse = reverse * 10 + digit;
            temp /= 10;
        }

        System.out.println("Sum of Digits: " + sum);
        System.out.println("Reverse: " + reverse);

        // Palindrome check
        if (original == reverse)
            System.out.println("Palindrome Number");
        else
            System.out.println("Not a Palindrome Number");

        // Prime number check
        boolean prime = num > 1;

        for (int i = 2; i <= num / i && prime; i++) {
            if (num % i == 0)
                prime = false;
        }

        if (prime)
            System.out.println("Prime Number");
        else
            System.out.println("Not a Prime Number");

        sc.close();
    }
}