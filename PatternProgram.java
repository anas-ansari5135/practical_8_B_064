import java.util.Scanner;

public class PatternProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input
        System.out.print("Enter symbol: ");
        String symbol = sc.next();

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        // Right Half Pyramid
        System.out.println("\nRight Half Pyramid:");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(symbol + " ");
            }
            System.out.println();
        }

        // Full Pyramid
        System.out.println("\nFull Pyramid:");
        for (int i = 1; i <= n; i++) {
            // spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // symbols
            for (int j = 1; j <= i; j++) {
                System.out.print(symbol + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}