import java.io.*;
import java.util.*;

/**
 * Processes grade files and outputs statistics.
 */
public class Grades {

    /**
     * Prompts user for input file path.
     * @return input file path
     * @throws IOException if file not found
     */
    public static String getInFile() throws IOException {
        Scanner sc = new Scanner(System.in);
        File file;
        String path;
        while (true) {
            System.out.print("Enter the name of the input file (ie input.txt): ");
            path = sc.nextLine();
            file = new File(path);
            if (file.exists()) {
                return path;
            } else {
                System.out.println("File not found. Try again.");
            }
        }
    }

    /**
     * Prompts user for output file path.
     * @return output file path
     */
    public static String getOutFile() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the name of the output file (ie output.txt): ");
        return sc.nextLine();
    }

    /**
     * Processes grades from input file and writes statistics to output file.
     * @param inFile input file path
     * @param outFile output file path
     * @throws IOException if file I/O fails
     */
    public static void processFile(String inFile, String outFile) throws IOException {
        Scanner fileScanner = new Scanner(new File(inFile));
        PrintWriter writer = new PrintWriter(outFile);

        int setCount = 1;
        while (fileScanner.hasNextLine()) {
            Scanner lineScanner = new Scanner(fileScanner.nextLine());
            int countA=0, countB=0, countC=0, countD=0, countF=0;
            int high = Integer.MIN_VALUE, low = Integer.MAX_VALUE, sum = 0, count = 0;

            while (lineScanner.hasNextInt()) {
                int score = lineScanner.nextInt();
                if (score == -1) break;

                // Grade classification
                if (score >= 90) countA++;
                else if (score >= 80) countB++;
                else if (score >= 70) countC++;
                else if (score >= 60) countD++;
                else countF++;

                // Stats
                if (score > high) high = score;
                if (score < low) low = score;
                sum += score;
                count++;
            }

            writer.println("Set " + setCount + " of grades calculated");
            if (count == 0) {
                writer.println("No grades to average");
            } else {
                writer.println("Number of As: " + countA);
                writer.println("Number of Bs: " + countB);
                writer.println("Number of Cs: " + countC);
                writer.println("Number of Ds: " + countD);
                writer.println("Number of Fs: " + countF);
                writer.println("The high score was: " + high);
                writer.println("The low score was: " + low);
                writer.printf("The avg score is: %.1f%n", (double) sum / count);
            }
            writer.println();
            setCount++;
        }

        writer.close();
        System.out.println("Grade processing completed");
        System.out.println("You can retrieve the output file at, " + outFile);
    }

    public static void main(String[] args) throws IOException {
        String inFile = getInFile();
        String outFile = getOutFile();
        processFile(inFile, outFile);
    }
}