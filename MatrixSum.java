import java.util.Scanner;

public class MatrixSum {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter size of square matrix: ");
        int n = input.nextInt();

        int[][] matrix = new int[n][n];

        // Input matrix
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = input.nextInt();
            }
        }

        // Sum of rows
        System.out.println("\nSum of rows:");
        for (int i = 0; i < n; i++) {
            int rowSum = 0;
            for (int j = 0; j < n; j++) {
                rowSum += matrix[i][j];
            }
            System.out.println("Row " + (i + 1) + " sum = " + rowSum);
        }

        // Sum of columns
        System.out.println("\nSum of columns:");
        for (int j = 0; j < n; j++) {
            int colSum = 0;
            for (int i = 0; i < n; i++) {
                colSum += matrix[i][j];
            }
            System.out.println("Column " + (j + 1) + " sum = " + colSum);
        }

        // Diagonal sums
        int forwardDiagonal = 0;
        int reverseDiagonal = 0;

        for (int i = 0; i < n; i++) {
            forwardDiagonal += matrix[i][i];           // main diagonal
            reverseDiagonal += matrix[i][n - 1 - i];  // reverse diagonal
        }

        System.out.println("\nForward diagonal sum = " + forwardDiagonal);
        System.out.println("Reverse diagonal sum = " + reverseDiagonal);

        input.close();
    }
}
