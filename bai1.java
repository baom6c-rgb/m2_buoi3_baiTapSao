import java.util.Scanner;

public class bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        double[][] matrix = new double[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Enter element at position [" + i + "][" + j + "]: ");
                matrix[i][j] = sc.nextDouble();
            }
        }

        System.out.print("Enter column index to sum (0 - " + (cols - 1) + "): ");
        int columnIndex = sc.nextInt();

        if (columnIndex < 0 || columnIndex >= cols) {
            System.out.println("Invalid column index!");
            return;
        }

        double sum = 0;
        for (int i = 0; i < rows; i++) {
            sum += matrix[i][columnIndex];
        }
        System.out.println("Sum of column " + columnIndex + " is: " + sum);
    }
}
