import java.util.Scanner;

public class bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of square matrix (n): ");
        int n = sc.nextInt();

        double[][] matrix = new double[n][n];

        System.out.println("Enter elements of the matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("Element [" + i + "][" + j + "]: ");
                matrix[i][j] = sc.nextDouble();
            }
        }
        double sum = 0;
        for (int i = 0; i < n; i++) {
            sum += matrix[i][i];
        System.out.println("Sum of the main diagonal is: " + sum);
    }
}
