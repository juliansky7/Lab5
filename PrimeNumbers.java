import java.util.Scanner;

/**
 * Tests numbers for primality.
 */
public class PrimeNumbers {

    /**
     * Determines if a number is prime.
     * @param n number to test
     * @return true if prime, false otherwise
     */
    public static boolean testForPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String again;

        do {
            System.out.print("Enter a whole number >2 to test if prime: ");
            int num = sc.nextInt();

            if (testForPrime(num)) {
                System.out.println(num + " is prime");
            } else {
                System.out.println(num + " is not prime");
            }

            System.out.print("Enter yes to test another number, no to quit: ");
            again = sc.next();
        } while (again.equalsIgnoreCase("yes"));
    }
}
