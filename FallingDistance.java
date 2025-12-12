import java.util.Scanner;

/**
 * Computes falling distance for a given time.
 */
public class FallingDistance {
    public static final double ACCELERATION = 9.8;

    /**
     * Calculates the distance an object falls in a given time.
     * @param seconds time in seconds
     * @return distance in meters
     */
    public static double getDistance(int seconds) {
        return 0.5 * ACCELERATION * Math.pow(seconds, 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Please enter how many seconds to compute: ");
        int maxSeconds = sc.nextInt();

        System.out.printf("%-10s %-10s%n", "Time(secs)", "Distance(m)");
        System.out.println("========== ==========");
        for (int t = 1; t <= maxSeconds; t++) {
            System.out.printf("%-10d %-10.1f%n", t, getDistance(t));
        }
    }
}
