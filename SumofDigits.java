import java.util.Scanner;

public class SumOfDigits {

    static int sumOfDigits(int n) {
        n = Math.abs(n);             // handle negative numbers
        int sum = 0;
        while (n != 0) {
            sum += n % 10;           // add last digit
            n = n / 10;              // remove last digit
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.println("Sum of digits of " + n + " = " + sumOfDigits(n));
        sc.close();
    }
}